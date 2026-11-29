# Step 3 · Irrigation JUnit test plan

Pair 2 (Testing), issue #164. Source: [Pair 1's test design](../../TW.02.01-test-design.md) completed at 0468fd2. Annex A.4 suggests the names TC03C-01 through TC03C-11. We use the IDs below so each TC row in Annex A.1, each EG case from section 4.4 and each side of every section 9 pair has its own JUnit method and display name, including repeated inputs.

## Annex A.1 · Recommendation matrix

| ID | Moisture (%) | Temperature (°C) | Rain | Time | Expected recommendation | Annex A.2 row |
|---|---:|---:|---|---|---|---|
| TC-01 | 80 | 3 | true | 10:00 | Emergency Drainage | 1 |
| TC-02 | 85 | 2 | true | 10:00 | Emergency Drainage | 1 |
| TC-03 | 70 | 4 | true | 10:00 | Emergency Drainage | 1 |
| TC-04 | 80 | 3 | false | 10:00 | Emergency Drainage | 1 |
| TC-05 | 70 | 3 | false | 10:00 | Emergency Drainage | 1 |
| TC-06 | 80 | 26 | false | 10:00 | No Action | 5 |
| TC-07 | 30 | 30 | false | 10:00 | Light Watering | 4c |
| TC-08 | 15 | 30 | false | 10:00 | Heavy Watering | 4b |
| TC-09 | 5 | 3 | true | 13:00 | Critical Watering | 2 |
| TC-10 | 5 | 3 | false | 13:00 | Critical Watering | 2 |
| TC-11 | 5 | 3 | true | 10:00 | Do Not Water | 3 |
| TC-12 | 35 | 30 | true | 13:00 | Do Not Water | 3 |
| TC-13 | 35 | 30 | false | 13:00 | Postpone Watering | 4a |
| TC-14 | 25 | 30 | false | 13:00 | Postpone Watering | 4a |
| TC-15 | 20 | 30 | false | 13:00 | Postpone Watering | 4a |
| TC-16 | 19 | 30 | false | 13:00 | Postpone Watering | 4a |
| TC-17 | 15 | 30 | true | 13:00 | Do Not Water | 3 |
| TC-18 | 80 | 30 | false | 13:00 | No Action | 5 |
| TC-19 | 80 | 30 | true | 13:00 | No Action | 5 |
| TC-20 | 95 | 3 | true | 13:00 | Emergency Drainage | 1 |
| TC-21 | 95 | 6 | true | 13:00 | No Action | 5 |
| TC-22 | 95 | 6 | false | 13:00 | No Action | 5 |
| TC-23 | 45 | 30 | true | 13:00 | No Action | 5 |
| TC-24 | 45 | 30 | false | 13:00 | No Action | 5 |
| TC-25 | 35 | 30 | false | 13:30 | Postpone Watering | 4a |
| TC-26 | 25 | 30 | false | 13:30 | Postpone Watering | 4a |
| TC-27 | 20 | 30 | false | 13:30 | Postpone Watering | 4a |
| TC-28 | 19 | 30 | false | 13:30 | Postpone Watering | 4a |
| TC-29 | 30 | 30 | true | 11:00 | Do Not Water | 3 |
| TC-30 | 30 | 30 | false | 11:00 | Light Watering | 4c |
| TC-31 | 5 | 3 | true | 13:00 | Critical Watering | 2 |
| TC-32 | 10 | 3 | false | 13:00 | No Action | 5 |
| TC-33 | 9 | 3 | false | 13:00 | Critical Watering | 2 |
| TC-34 | 9 | 3 | false | 11:00 | No Action | 5 |
| TC-35 | 95 | 3 | true | 13:30 (peak) | Emergency Drainage | 1 |
| TC-36 | 70 | 3 | true | 13:30 (peak) | Emergency Drainage | 1 |
| TC-37 | 70 | 6 | true | 13:30 (peak) | No Action | 5 |
| TC-38 | 70 | 6 | false | 13:30 (peak) | No Action | 5 |
| TC-39 | 30 | 30 | true | 11:00 (not peak) | Do Not Water | 3 |
| TC-40 | 30 | 30 | false | 11:00 (not peak) | Light Watering | 4c |
| TC-41 | 5 | 3 | true | 13:00 | Critical Watering | 2 |
| TC-42 | 80 | 30 | false | 13:00 | No Action | 5 |
| TC-43 | 80 | 30 | true | 13:00 | No Action | 5 |

## Section 9 · MC/DC pairs

Inputs are moisture (%), temperature (°C), rain forecast and time, in that order.

| ID | Condition | Inputs | Expected recommendation |
|---|---|---|---|
| MCDC-01A | D1: moisture > 60 | 61 / 3 / false / 10:00 | Emergency Drainage |
| MCDC-01B | D1: moisture > 60 | 60 / 3 / false / 10:00 | No Action |
| MCDC-02A | D1: temperature < 5 | 61 / 4 / false / 10:00 | Emergency Drainage |
| MCDC-02B | D1: temperature < 5 | 61 / 5 / false / 10:00 | No Action |
| MCDC-03A | D2: peak hours | 9 / 20 / false / 12:00 | Critical Watering |
| MCDC-03B | D2: peak hours | 9 / 20 / false / 11:59 | No Action |
| MCDC-04A | D2: moisture < 10 | 9 / 20 / false / 13:00 | Critical Watering |
| MCDC-04B | D2: moisture < 10 | 10 / 20 / false / 13:00 | No Action |
| MCDC-05A | D3: rain forecast | 39 / 20 / true / 10:00 | Do Not Water |
| MCDC-05B | D3: rain forecast | 39 / 20 / false / 10:00 | No Action |
| MCDC-06A | D3: moisture < 40 | 39 / 20 / true / 10:00 | Do Not Water |
| MCDC-06B | D3: moisture < 40 | 40 / 20 / true / 10:00 | No Action |
| MCDC-07A | D4: no rain | 40 / 26 / false / 10:00 | Light Watering |
| MCDC-07B | D4: no rain | 40 / 26 / true / 10:00 | No Action |
| MCDC-08A | D4: temperature > 25 | 40 / 26 / false / 10:00 | Light Watering |
| MCDC-08B | D4: temperature > 25 | 40 / 25 / false / 10:00 | No Action |
| MCDC-09A | D4: moisture <= 40 | 40 / 26 / false / 10:00 | Light Watering |
| MCDC-09B | D4: moisture <= 40 | 41 / 26 / false / 10:00 | No Action |
| MCDC-10A | D4a: peak hours | 30 / 26 / false / 15:59 | Postpone Watering |
| MCDC-10B | D4a: peak hours | 30 / 26 / false / 16:00 | Light Watering |
| MCDC-11A | D4b: moisture < 20 | 19 / 26 / false / 10:00 | Heavy Watering |
| MCDC-11B | D4b: moisture < 20 | 20 / 26 / false / 10:00 | Light Watering |

## Section 4.4 · Error guessing

| ID | Inputs (moisture / temperature / rain / time) | Expected outcome from the design | Observable result |
|---|---|---|---|
| EG-01 | -5 / 20 / false / 10:00 | InvalidReadingException | Constructor throws |
| EG-02 | 101 / 20 / false / 10:00 | InvalidReadingException | Constructor throws |
| EG-03 | Double.NaN / 20 / false / 10:00 | InvalidReadingException | Constructor throws |
| EG-04 | 30 / Double.POSITIVE_INFINITY / false / 10:00 | InvalidReadingException | Constructor throws |
| EG-05 | 30 / 20 / false / null | InvalidReadingException | Constructor throws |
| EG-06 | 30 / 30 / y / 11:00 | Rain forecast = true | Console returns Do Not Water (Annex A.2 row 3) |
| EG-07 | 30 / 30 / n / 11:00 | Rain forecast = false | Console returns Light Watering (row 4c) |
| EG-08 | 30 / 26 / false / 00:00 | Not peak hours | Light Watering (row 4c) |
| EG-09 | 30 / 26 / false / 12:00 | Peak hours start (included) | Postpone Watering (row 4a) |
| EG-10 | 30 / 26 / false / 15:59 | Peak hours (still included) | Postpone Watering (row 4a) |
| EG-11 | 30 / 26 / false / 16:00 | Peak hours end (not included) | Light Watering (row 4c) |
| EG-12 | 30 / 26 / false / 23:59 | Not peak hours | Light Watering (row 4c) |

## Section 4.3 · Additional boundary values (derived by Pair 2)

Each row fixes the other three inputs to expose the boundary through the public API. Recommendation expectations come solely from Annex A.2. The exception expectation comes from section 2 TU-08 and [README Q1](../../README.md#decisions-on-the-statement).

| ID | Boundary input | Fixed inputs | Expected outcome | Why the decision is reachable |
|---|---|---|---|---|
| BV-01 | Moisture 0 | 20 °C, false, 13:00 | Critical Watering | At the valid minimum, drainage is false and peak hours enable row 2. |
| BV-02 | Moisture -1 | 20 °C, false, 13:00 | InvalidReadingException | Temperature and time are valid, isolating the moisture rejection in TU-08 and Q1. |
| BV-03 | Moisture 100 | 4 °C, false, 10:00 | Emergency Drainage | At the valid maximum, cold temperature enables row 1. |
| BV-04 | Moisture 11 | 20 °C, false, 13:00 | No Action | Peak hours expose the critical cutoff. Moisture exceeds it, and dry weather at 20 °C leaves row 5. |
| BV-05 | Moisture 21 | 26 °C, false, 10:00 | Light Watering | Hot, dry conditions outside peak hours reach row 4. Moisture above 20 selects row 4c. |
| BV-06 | Moisture 59 | 4 °C, false, 10:00 | No Action | Cold temperature exposes the drainage cutoff. Moisture below 60 misses row 1 and no later rule applies before row 5. |
| BV-07 | Temperature 24 °C | 40% moisture, false, 10:00 | No Action | Dry weather and moisture of 40 satisfy the other row 4 conditions. Temperature below 25 leaves row 5. |

## Implementation and verification

1. Implement 43 TC, 22 MCDC, 12 EG and 7 BV methods. Put EG-06 and EG-07 in IrrigationConsoleTest and the other 82 in GreenhouseConditionsTest, in the corresponding packages under src/test/java.
2. Set the existing JaCoCo haltOnFailure flag to true in pom.xml.
3. Run mvn -B -ntp clean verify. Check Surefire counts and the JaCoCo line and branch counters. Record any design/code mismatch as D-xx with its inputs, expected value and observed value.

## Console cases added by Pair 2 (coverage, assignment ≥ 80 %)

Each segment separated by `/` is one input line. EOF marks the end of the stream. Each run uses its own input and output streams. The output column lists the required fragments in print order. For CON-10, each accepted spelling gets a fresh run with the other three inputs held constant.

| ID | Input lines | Expected output fragments | Return value | Source |
|---|---|---|---|---|
| CON-01 | 15 / 30 / n / 9:30 | `Recommendation: Heavy Watering` | HEAVY_WATERING | README, Run the program (example) |
| CON-02 | abc / 15 / 30 / n / 9:30 | `is not a number`, then `Recommendation: Heavy Watering` | HEAVY_WATERING | README, Run the program (retry a value) |
| CON-03 | 15 / 30 / maybe / y / 9:30 | `Answer y or n.`, then `Recommendation: Do Not Water` | DO_NOT_WATER | README, Run the program (retry a value); run() Javadoc |
| CON-04 | 15 / 30 / n / 24:00 / 9:30 | `is not a time`, then `Recommendation: Heavy Watering` | HEAVY_WATERING | README, Run the program (24:00 and retry) |
| CON-05 | 101 / 30 / n / 9:30 / 15 / 30 / n / 9:30 | `Invalid data:`, then `Please enter the data again.`, then `Recommendation: Heavy Watering` | HEAVY_WATERING | README, Run the program (out-of-range data); run() Javadoc |
| CON-06 | EOF before moisture (empty stream) | `No more input` | null | run() and endOfInput() Javadoc |
| CON-07 | 15 / EOF before temperature | `No more input` | null | run() and endOfInput() Javadoc |
| CON-08 | 15 / 30 / EOF before rain forecast | `No more input` | null | run() and endOfInput() Javadoc |
| CON-09 | 15 / 30 / n / EOF before time | `No more input` | null | run() and endOfInput() Javadoc |
| CON-10 | 15 / 30 / answer / 9:30, with answers `yes`, `YES`, `Y`, `no`, `NO`, `N` | Affirmative: `Recommendation: Do Not Water`. Negative: `Recommendation: Heavy Watering`. | DO_NOT_WATER for affirmative, HEAVY_WATERING for negative | readYesNo() and run() Javadoc |

The [README console section](../../README.md#run-the-program) and [IrrigationConsole Javadoc](../../src/main/java/es/uclm/iso2/irrigation/ui/IrrigationConsole.java) specify the behavior. The literal message fragments above are the Step 3 acceptance criteria supplied by Pair 2.

## Section 6 · Each use

Each valid each-use row in this group has a case in GreenhouseConditionsTest. The shared invalid cases are listed separately below.

| ID | Moisture (%) | Temperature (°C) | Rain | Time | Expected |
|---|---:|---:|---|---|---|
| EU-01 | 0 | 4 | true | 00:00 | Do Not Water |
| EU-02 | 9 | 5 | false | 11:59 | No Action |
| EU-03 | 10 | 6 | true | 12:00 | Do Not Water |
| EU-04 | 11 | 24 | false | 15:59 | No Action |
| EU-05 | 19 | 25 | true | 16:00 | Do Not Water |
| EU-06 | 20 | 26 | false | 23:59 | Light Watering |
| EU-07 | 21 | 4 | true | 00:00 | Do Not Water |
| EU-08 | 39 | 5 | false | 11:59 | No Action |
| EU-09 | 40 | 6 | true | 12:00 | No Action |
| EU-10 | 41 | 24 | false | 15:59 | No Action |
| EU-11 | 59 | 25 | true | 16:00 | No Action |
| EU-12 | 60 | 26 | false | 23:59 | No Action |
| EU-13 | 61 | 4 | true | 00:00 | Emergency Drainage |
| EU-14 | 100 | 5 | false | 11:59 | No Action |

## Section 6.1 · Shared invalid cases

Each row checks the GreenhouseConditions constructor in GreenhouseConditionsTest. The INV IDs also identify cases whose inputs occur under earlier EG or BV IDs.

| ID | Moisture (%) | Temperature (°C) | Rain | Time | Expected |
|---|---:|---:|---|---|---|
| INV-01 | -5 | 20 | false | 10:00 | InvalidReadingException |
| INV-02 | -1 | 20 | false | 10:00 | InvalidReadingException |
| INV-03 | 101 | 20 | false | 10:00 | InvalidReadingException |
| INV-04 | NaN | 20 | false | 10:00 | InvalidReadingException |
| INV-05 | 30 | NaN | false | 10:00 | InvalidReadingException |
| INV-06 | 30 | +Inf | false | 10:00 | InvalidReadingException |
| INV-07 | 30 | -Inf | false | 10:00 | InvalidReadingException |
| INV-08 | 30 | 20 | false | null | InvalidReadingException |

## Section 7 · Pairwise

Each valid pairwise row in this group has a case in GreenhouseConditionsTest. The shared invalid cases are executed once under their own INV IDs.

| ID | Moisture (%) | Temperature (°C) | Rain | Time | Expected |
|---|---:|---:|---|---|---|
| PW-01 | 21 | 5 | false | 16:00 | No Action |
| PW-02 | 39 | 24 | true | 11:59 | Do Not Water |
| PW-03 | 0 | 6 | false | 11:59 | No Action |
| PW-04 | 0 | 26 | true | 16:00 | Do Not Water |
| PW-05 | 59 | 24 | false | 23:59 | No Action |
| PW-06 | 11 | 4 | false | 15:59 | No Action |
| PW-07 | 19 | 25 | false | 00:00 | No Action |
| PW-08 | 60 | 6 | true | 12:00 | No Action |
| PW-09 | 61 | 26 | false | 12:00 | No Action |
| PW-10 | 9 | 5 | true | 15:59 | Critical Watering |
| PW-11 | 11 | 25 | true | 23:59 | Do Not Water |
| PW-12 | 10 | 4 | true | 00:00 | Do Not Water |
| PW-13 | 60 | 24 | false | 00:00 | No Action |
| PW-14 | 100 | 4 | true | 16:00 | Emergency Drainage |
| PW-15 | 100 | 25 | false | 11:59 | No Action |
| PW-16 | 20 | 26 | false | 15:59 | Postpone Watering |
| PW-17 | 9 | 25 | false | 12:00 | Critical Watering |
| PW-18 | 40 | 5 | false | 23:59 | No Action |
| PW-19 | 41 | 6 | false | 00:00 | No Action |
| PW-20 | 21 | 4 | true | 11:59 | Do Not Water |
| PW-21 | 39 | 6 | false | 16:00 | No Action |
| PW-22 | 40 | 24 | true | 12:00 | No Action |
| PW-23 | 41 | 26 | true | 23:59 | No Action |
| PW-24 | 61 | 24 | true | 15:59 | No Action |
| PW-25 | 59 | 5 | true | 00:00 | No Action |
| PW-26 | 20 | 25 | true | 16:00 | Do Not Water |
| PW-27 | 19 | 26 | true | 11:59 | Do Not Water |
| PW-28 | 10 | 5 | false | 11:59 | No Action |
| PW-29 | 41 | 4 | false | 12:00 | No Action |
| PW-30 | 59 | 25 | false | 15:59 | No Action |
| PW-31 | 9 | 4 | false | 23:59 | No Action |
| PW-32 | 61 | 6 | true | 23:59 | No Action |
| PW-33 | 19 | 5 | false | 12:00 | No Action |
| PW-34 | 100 | 26 | false | 00:00 | No Action |
| PW-35 | 9 | 24 | false | 16:00 | No Action |
| PW-36 | 19 | 6 | true | 15:59 | Do Not Water |
| PW-37 | 19 | 24 | true | 23:59 | Do Not Water |
| PW-38 | 39 | 5 | true | 15:59 | Do Not Water |
| PW-39 | 59 | 6 | true | 12:00 | No Action |
| PW-40 | 20 | 5 | false | 00:00 | No Action |
| PW-41 | 0 | 4 | false | 15:59 | Critical Watering |
| PW-42 | 60 | 26 | false | 15:59 | No Action |
| PW-43 | 41 | 5 | false | 16:00 | No Action |
| PW-44 | 11 | 24 | true | 12:00 | Do Not Water |
| PW-45 | 60 | 25 | false | 11:59 | No Action |
| PW-46 | 40 | 6 | false | 00:00 | No Action |
| PW-47 | 10 | 25 | true | 16:00 | Do Not Water |
| PW-48 | 21 | 24 | false | 00:00 | No Action |
| PW-49 | 21 | 26 | true | 23:59 | Do Not Water |
| PW-50 | 61 | 4 | false | 16:00 | Emergency Drainage |
| PW-51 | 40 | 25 | true | 11:59 | No Action |
| PW-52 | 59 | 26 | true | 16:00 | No Action |
| PW-53 | 61 | 25 | true | 11:59 | No Action |
| PW-54 | 20 | 24 | true | 23:59 | Do Not Water |
| PW-55 | 100 | 24 | false | 23:59 | No Action |
| PW-56 | 0 | 25 | true | 23:59 | Do Not Water |
| PW-57 | 39 | 4 | true | 12:00 | Do Not Water |
| PW-58 | 11 | 6 | false | 00:00 | No Action |
| PW-59 | 10 | 26 | false | 15:59 | Postpone Watering |
| PW-60 | 60 | 4 | true | 23:59 | No Action |
| PW-61 | 100 | 5 | true | 12:00 | No Action |
| PW-62 | 9 | 6 | true | 00:00 | Do Not Water |
| PW-63 | 11 | 26 | true | 11:59 | Do Not Water |
| PW-64 | 0 | 24 | false | 12:00 | Critical Watering |
| PW-65 | 41 | 25 | false | 11:59 | No Action |
| PW-66 | 11 | 5 | false | 16:00 | No Action |
| PW-67 | 39 | 25 | false | 00:00 | No Action |
| PW-68 | 10 | 6 | true | 12:00 | Do Not Water |
| PW-69 | 21 | 6 | true | 15:59 | Do Not Water |
| PW-70 | 40 | 4 | true | 16:00 | No Action |
| PW-71 | 20 | 4 | false | 11:59 | No Action |
| PW-72 | 9 | 26 | false | 11:59 | Heavy Watering |
| PW-73 | 100 | 6 | false | 15:59 | No Action |
| PW-74 | 0 | 5 | false | 00:00 | No Action |
| PW-75 | 60 | 5 | false | 16:00 | No Action |
| PW-76 | 61 | 5 | true | 00:00 | No Action |
| PW-77 | 21 | 25 | false | 12:00 | No Action |
| PW-78 | 40 | 26 | true | 15:59 | No Action |
| PW-79 | 39 | 26 | true | 23:59 | Do Not Water |
| PW-80 | 20 | 6 | true | 12:00 | Do Not Water |
| PW-81 | 19 | 4 | false | 16:00 | No Action |
| PW-82 | 10 | 24 | true | 23:59 | Do Not Water |
| PW-83 | 59 | 4 | false | 11:59 | No Action |
| PW-84 | 41 | 24 | false | 15:59 | No Action |
