# Expense Rule Engine

An in-memory rule engine that validates travel expenses against a configurable set of rules and reports violations. Built so new rules can be added without touching the core evaluation logic.

## Problem

Given a list of expenses (each with an id, trip id, amount, and type), evaluate them against two kinds of rules:

- **Expense rules** — apply to a single expense (e.g. "restaurant expense ≤ $75", "airfare is disallowed").
- **Trip rules** — apply to all expenses in a trip together (e.g. "trip total ≤ a cap").

The engine returns the list of violations found.

## Design

The core idea: the engine knows nothing about specific rules. It only knows the `ExpenseRule` and `TripRule` interfaces. Rules are supplied from outside, so adding a rule never changes the engine.

```
App                → wires everything, holds the sample data
RuleManagerRunner  → pulls rules from the registry, calls the engine, prints results
RuleEngine         → interface; SimpleRuleEngine is the implementation
RuleRegistry       → builds and holds the rule configuration
ExpenseRule        → interface: checkExpense(Expense) -> Optional<Violation>
TripRule           → interface: checkTrip(tripId, expenses) -> Optional<Violation>
Violation          → the result of a broken rule
```

### Key decisions

**Strategy pattern for rules.** Each rule is its own class behind a common interface. `MaxAmountRule` and `DisallowRule` implement `ExpenseRule`; `TripTotalMaxRule` implements `TripRule`. The engine loops over them blindly. No `switch` on expense type anywhere.

**Parameterised rules over hardcoded ones.** `MaxAmountRule` takes its threshold in the constructor, so one class covers the $75 restaurant cap, the $200 accommodation cap, and the global cap. Thresholds live in `RuleRegistry`, not in the rule code.

**Registry separates config from logic.** Which rule applies to which expense type is data in `RuleRegistry`, not branching in the engine. Changing the ruleset is a config change.

**`Optional<Violation>` return.** A rule returns `Optional.empty()` when the expense passes. No nulls, no exceptions for control flow.

**Rule dispatch.** Expenses are matched to rules by type via a `Map<ExpenseType, List<ExpenseRule>>`. A separate "all expenses" list holds rules that apply regardless of type (the global cap). Trip rules run once over the whole list.

## How to run

From the project root:

```bash
javac -d bin $(find . -name "*.java")
java -cp bin App
```

`App.main` builds a sample list of expenses, runs the engine, and prints each violation message.

## Assumptions

- All expenses passed in a single run belong to the **same trip**. The trip-level rule reads `expenses.get(0).getTripId()`. Multiple trips in one batch are not grouped.
- Expense types are a fixed enum. A new type is a code change (new enum constant + a registry entry).
- Every expense type that can appear has an entry in the type→rules map. A type with no entry is not handled defensively.
- Single-threaded. The engine is stateless per call and the registry hands out fresh collections, but no concurrent access is assumed or guarded.
- Amounts are `Double`. No currency or rounding concerns.

## Tradeoffs

- **Two rule interfaces (`ExpenseRule`, `TripRule`) instead of one.** Simpler to read, but the engine has to know about both scopes. A single `Rule` type evaluated against a shared context would let a new *scope* (per-category, per-vendor, per-month) slot in without changing the engine signature. Chose clarity now; noted the ceiling.
- **Static `RuleRegistry`.** Fast to wire, but rulesets can't be injected per run, which makes it harder to unit-test the engine against a custom ruleset.
- **`Violation` carries only a message.** Easy to print, but it can't be grouped by expense or trip without parsing the string. Adding `expenseId` / `tripId` fields would enable richer output.

## Extension points

- **New expense rule** — implement `ExpenseRule`, register it in `RuleRegistry`. No engine change.
- **New trip rule** — implement `TripRule`, add it to the trip rules list. No engine change.
- **New expense type** — add the enum constant and its rules in `RuleRegistry`.

## Package layout

```
src/
  App.java                     entry point + sample data
  RuleManagerRunner.java       orchestration
lib/
  models/                      Expense, ExpenseType
  registry/                    RuleRegistry
  services/                    RuleEngine + SimpleRuleEngine
  services/rules/              ExpenseRule, TripRule, Violation
  services/rules/impl/         MaxAmountRule, DisallowRule, TripTotalMaxRule
  utils/                       ExpenseUtils
```
