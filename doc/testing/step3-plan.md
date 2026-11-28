# Step 3 · Irrigation JUnit test plan

Pair 2 (Testing), issue #164. Source: [Pair 1's test design](../../TW.02.01-test-design.md) at 9742621. Section 9 suggests the names TC03C-01 through TC03C-11. We use the IDs below so each row in sections 5 and 4.4 and each side of every section 7 pair has its own JUnit method and display name, including repeated inputs.

## Section 5 · Recommendation matrix

| ID | Moisture (%) | Temperature (°C) | Rain | Time | Expected recommendation | Section 6 row |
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

## Section 7 · MC/DC pairs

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
| EG-06 | 30 / 30 / y / 11:00 | Rain forecast = true | Console returns Do Not Water (section 6 row 3) |
| EG-07 | 30 / 30 / n / 11:00 | Rain forecast = false | Console returns Light Watering (row 4c) |
| EG-08 | 30 / 26 / false / 00:00 | Not peak hours | Light Watering (row 4c) |
| EG-09 | 30 / 26 / false / 12:00 | Peak hours start (included) | Postpone Watering (row 4a) |
| EG-10 | 30 / 26 / false / 15:59 | Peak hours (still included) | Postpone Watering (row 4a) |
| EG-11 | 30 / 26 / false / 16:00 | Peak hours end (not included) | Light Watering (row 4c) |
| EG-12 | 30 / 26 / false / 23:59 | Not peak hours | Light Watering (row 4c) |

## Section 4.3 · Additional boundary values (derived by Pair 2)

Each row fixes the other three inputs to expose the boundary through the public API. Recommendation expectations come solely from section 6. The exception expectation comes from section 2 TU-08 and [README Q1](../../README.md#decisions-on-the-statement).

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
