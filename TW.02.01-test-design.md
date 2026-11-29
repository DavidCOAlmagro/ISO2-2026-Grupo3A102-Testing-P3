# TW.02.01 – Test Design (Pair 1)

_Problem 3 (ET.02.04, Irrigation) – Step 2: Test design_

**Authors:** Marcos Loro Carrasco, Ignacio Romero Torres

**Subgroup:** Pair 1

**Issue:** [Step 2 (#163)](https://github.com/igrt08-uclm/2026-ISO2-3A1.02/issues/163)

**Specification:** ET.02.04 and [README decisions Q1–Q8](README.md#decisions-on-the-statement)

| Step | Responsible pair |
|---|---|
| 1. Program | Pair 3 |
| 2. Test design | Pair 1 |
| 3. JUnit tests | Pair 2 |

---

## 1. Pseudocode

```text
GreenhouseConditions(soilMoisture, temperature, rainForecast, timeOfDay):
    IF soilMoisture is NaN OR soilMoisture < 0 OR soilMoisture > 100:
        THROW InvalidReadingException
    IF temperature is not finite:
        THROW InvalidReadingException
    IF timeOfDay is null:
        THROW InvalidReadingException
    STORE soilMoisture, temperature, rainForecast and timeOfDay

Recommendation recommend(GreenhouseConditions conditions):
    boolean peakHours = conditions.timeOfDay >= 12:00 AND conditions.timeOfDay < 16:00

    IF conditions.soilMoisture > 60 AND conditions.temperature < 5:
        RETURN Emergency Drainage

    IF peakHours AND conditions.soilMoisture < 10:
        RETURN Critical Watering

    IF conditions.rainForecast AND conditions.soilMoisture < 40:
        RETURN Do Not Water

    IF NOT conditions.rainForecast AND conditions.temperature > 25 AND conditions.soilMoisture <= 40:
        IF peakHours:
            RETURN Postpone Watering
        IF conditions.soilMoisture < 20:
            RETURN Heavy Watering
        RETURN Light Watering  // 20 <= moisture <= 40 (Q6)

    RETURN No Action
```

---

## 2. Test units

Recommendation tests follow the rule order in Q3. Each row assumes the preceding rules have evaluated to false.

| # | Test unit | Description |
|---|---|---|
| TU-01 | `recommend()` – Emergency Drainage | Verify Emergency Drainage when moisture > 60 and temperature < 5 |
| TU-02 | `recommend()` – Critical Watering in peak hours | Verify Critical Watering when peak hours and moisture < 10 |
| TU-03 | `recommend()` – Do Not Water with rain | Verify Do Not Water when rain forecast and moisture < 40 |
| TU-04 | `recommend()` – Heavy Watering without rain, hot, low moisture | Verify Heavy Watering when no rain, temperature > 25 and moisture < 20 |
| TU-05 | `recommend()` – Light Watering without rain, hot, medium moisture | Verify Light Watering when no rain, temperature > 25 and 20 ≤ moisture ≤ 40 |
| TU-06 | `recommend()` – Postpone Watering in peak hours | Verify Postpone Watering when no rain, temperature > 25, moisture ≤ 40 and peak hours |
| TU-07 | `recommend()` – No Action otherwise | Verify No Action in all other cases |
| TU-08 | Constructor – Invalid moisture | Verify InvalidReadingException when moisture is NaN, moisture < 0 or moisture > 100 |
| TU-09 | Constructor – Invalid temperature | Verify InvalidReadingException when temperature is NaN or infinite |
| TU-10 | Constructor – Null time | Verify InvalidReadingException when timeOfDay is null |

---

## 3. Variables

| Variable | Type | Valid values (Q1) | Description |
|---|---|---|---|
| Soil moisture | double | 0 to 100 % (both included) | Moisture level measured in percentage |
| Temperature | double | Any finite number (°C) | Temperature measurement |
| Rain forecast | boolean | true / false | Whether rain is forecast in the next 24 hours |
| Time of day | LocalTime | Any valid time; not null | Time of day for peak hours evaluation |

**Named constants from `GreenhouseConditions`:**
- `MIN_MOISTURE = 0`
- `MAX_MOISTURE = 100`
- `CRITICAL_MOISTURE = 10`
- `HEAVY_WATERING_MOISTURE = 20`
- `LIGHT_WATERING_MOISTURE = 40`
- `DRAINAGE_MOISTURE = 60`
- `COLD_TEMPERATURE = 5`
- `HOT_TEMPERATURE = 25`
- `PEAK_START = 12:00`
- `PEAK_END = 16:00`

---

## 4. Test values per variable

### 4.1 Equivalence classes

| Variable | Valid equivalence classes | Invalid equivalence classes |
|---|---|---|
| Soil moisture | [0, 100] (whole range) | < 0, > 100, NaN |
| Temperature | All finite double values | NaN, +∞, −∞ |
| Rain forecast | {true, false} | N/A |
| Time of day | Any non-null LocalTime | null |

### 4.2 Boundary values (limits from the README)

| Boundary | Value(s) | Rationale |
|---|---|---|
| Moisture lower bound | 0 | Included in valid range (Q1) |
| Moisture upper bound | 100 | Included in valid range (Q1) |
| Critical moisture threshold | 10 | Below → Critical Watering in peak hours; at or above → other rules apply |
| Heavy Watering threshold | 20 | Below → Heavy Watering; from 20 included → Light Watering (Q6) |
| Light Watering threshold | 40 | Below → Do Not Water with rain when reached; 40 → included in Light Watering when reached (Q6) |
| Drainage threshold | 60 | Above → Emergency Drainage if cold |
| Cold temperature threshold | 5 | Below → Emergency Drainage if moisture > 60 |
| Hot temperature threshold | 25 | Above → eligible for the watering rule; at or below → that rule is false |
| Peak start | 12:00 | Included in peak hours (Q2) |
| Peak end | 16:00 | Not included in peak hours (Q2) |

### 4.3 Test values per boundary

| Boundary | Test values (boundary value analysis) | Pair 2 references |
|---|---|---|
| Moisture 0 | 0 (valid), −1 (invalid) | BV-01, BV-02 |
| Moisture 100 | 100 (valid), 101 (invalid) | BV-03 |
| Moisture 10 | 9 (below), 10 (at), 11 (above) | BV-04 |
| Moisture 20 | 19 (below), 20 (at), 21 (above) | BV-05 |
| Moisture 40 | 39 (below), 40 (at), 41 (above) | — |
| Moisture 60 | 59 (below), 60 (at), 61 (above) | BV-06 |
| Temperature 5 | 4 (below), 5 (at), 6 (above) | — |
| Temperature 25 | 24 (below), 25 (at), 26 (above) | BV-07 |
| Time of day (day endpoints at minute precision) | 00:00 (first minute), 23:59 (last minute) | — |
| Time of day (peak start) | 11:59 (minute before), 12:00 (first peak minute) | — |
| Time of day (peak end) | 15:59 (last peak minute), 16:00 (first minute after peak) | — |

### 4.4 Error guessing test values

| Scenario | Test value (error guessing) | Expected outcome | Pair 2 reference |
|---|---|---|---|
| Negative moisture | −5 | InvalidReadingException | EG-01 |
| Over 100% moisture | 101 | InvalidReadingException | EG-02 |
| NaN moisture | Double.NaN | InvalidReadingException | EG-03 |
| Positive infinite temperature | +∞ (`Double.POSITIVE_INFINITY`) | InvalidReadingException | EG-04 |
| Negative infinite temperature | −∞ (`Double.NEGATIVE_INFINITY`) | InvalidReadingException | — |
| NaN temperature | `Double.NaN` | InvalidReadingException | — |
| Null time | null | InvalidReadingException | EG-05 |
| Rain = "y" (yes) | true | Rain forecast = true | EG-06 |
| Rain = "n" (no) | false | Rain forecast = false | EG-07 |
| 00:00 (midnight) | LocalTime.MIDNIGHT | Not peak hours | EG-08 |
| 12:00 (noon) | LocalTime.of(12, 0) | Peak hours start (included) | EG-09 |
| 15:59 | LocalTime.of(15, 59) | Peak hours (still included) | EG-10 |
| 16:00 | LocalTime.of(16, 0) | Peak hours end (not included) | EG-11 |
| 23:59 | LocalTime.of(23, 59) | Not peak hours | EG-12 |

The time samples listed under error guessing also exercise boundaries in Section 4.3. The `EG-*` and `BV-*` references identify existing cases in the [Step 3 test plan](doc/testing/step3-plan.md).

### 4.5 Values used for the combinatorial designs

The valid sets use the boundary values and both rain states. The invalid sets use the out-of-range moisture boundaries and error-guessing values.

| Variable | Valid values | Invalid values |
|---|---|---|
| Soil moisture | 0, 9, 10, 11, 19, 20, 21, 39, 40, 41, 59, 60, 61, 100 | -5, -1, 101, NaN |
| Temperature | 4, 5, 6, 24, 25, 26 | NaN, +∞, −∞ |
| Rain forecast | true, false | – |
| Time of day | 00:00, 11:59, 12:00, 15:59, 16:00, 23:59 | null |

---

## 5. Maximum number of test cases

All values: 18 × 9 × 2 × 7 = **2268**. Only valid values: 14 × 6 × 2 × 6 = **1008**.

These counts are the Cartesian products of the selected values in Section 4.5. The all-values count includes combinations with more than one invalid input.

---

## 6. Each use

The 14 valid rows cover every selected valid value at least once. Moisture has 14 values, so at least 14 valid rows are needed. The eight additional cases each isolate one invalid value because the constructor stops at the first validation failure. The suite contains **22 cases**.

| ID | Moisture | Temperature | Rain | Time | Expected |
|---|---|---|---|---|---|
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

### 6.1 Invalid cases shared by Sections 6–8

| ID | Moisture | Temperature | Rain | Time | Expected |
|---|---|---|---|---|---|
| INV-01 | -5 | 20 | false | 10:00 | InvalidReadingException |
| INV-02 | -1 | 20 | false | 10:00 | InvalidReadingException |
| INV-03 | 101 | 20 | false | 10:00 | InvalidReadingException |
| INV-04 | NaN | 20 | false | 10:00 | InvalidReadingException |
| INV-05 | 30 | NaN | false | 10:00 | InvalidReadingException |
| INV-06 | 30 | +Inf | false | 10:00 | InvalidReadingException |
| INV-07 | 30 | -Inf | false | 10:00 | InvalidReadingException |
| INV-08 | 30 | 20 | false | null | InvalidReadingException |

---

## 7. Pairwise

The class AETG algorithm (T.04, slide 44) builds one row at a time by selecting the candidate that covers the most outstanding value pairs. This suite uses 50 candidates per step and random seed 160.

The valid model has **256 pairs** across the six pairs of variables. Moisture paired with temperature alone requires 14 × 6 = 84 rows because a row covers just one such pair. Moisture paired with time gives the same bound. The 84 `PW-*` rows below cover all 256 pairs and attain that bound. Add the eight `INV-*` cases from Section 6.1 to exercise invalid inputs separately, for **92 cases**.

The independent PICT run used the model below. See Annex A.6 for its output and coverage check.

PICT model (`pict model.txt /o:2`):

```text
moisture: 0, 9, 10, 11, 19, 20, 21, 39, 40, 41, 59, 60, 61, 100
temperature: 4, 5, 6, 24, 25, 26
rain: true, false
time: 00:00, 11:59, 12:00, 15:59, 16:00, 23:59
```

| ID | Moisture | Temperature | Rain | Time | Expected |
|---|---|---|---|---|---|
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

---

## 8. Decision coverage

Case inputs and expected results are listed in Annex A.1 for `TC-*` and Section 6.1 for `INV-*`. Each listed case reaches the decision under test.

| Decision | True | False |
|---|---|---|
| Constructor: moisture not valid | INV-01 to INV-04 | TC-01 |
| Constructor: temperature not finite | INV-05 to INV-07 | TC-01 |
| Constructor: time is null | INV-08 | TC-01 |
| D1: Emergency Drainage | TC-01 | TC-06 |
| D2: Critical Watering | TC-09 | TC-11 |
| D3: Do Not Water | TC-11 | TC-07 |
| D4: watering | TC-07 | TC-06 |
| D4a: peak hours | TC-13 | TC-07 |
| D4b: moisture < 20 | TC-08 | TC-07 |

The three validation branches and six recommendation branches each evaluate to true and false at least once. The selected cases also exercise the computed `peakHours` predicate both ways (TC-09 and TC-11).

---

## 9. MC/DC coverage

Inputs are listed as soil moisture (%), temperature (°C), rain forecast and time. In each pair only the input for the named condition changes. Earlier decisions are false in both cases, so the decision under test is reached. At 40% moisture, D3 is false even when rain is forecast.

| Condition | Case A | Expected A | Case B | Expected B |
|---|---|---|---|---|
| D1: moisture > 60 | MCDC-01A / 61 / 3 / false / 10:00 | Emergency Drainage | MCDC-01B / 60 / 3 / false / 10:00 | No Action |
| D1: temperature < 5 | MCDC-02A / 61 / 4 / false / 10:00 | Emergency Drainage | MCDC-02B / 61 / 5 / false / 10:00 | No Action |
| D2: peak hours | MCDC-03A / 9 / 20 / false / 12:00 | Critical Watering | MCDC-03B / 9 / 20 / false / 11:59 | No Action |
| D2: moisture < 10 | MCDC-04A / 9 / 20 / false / 13:00 | Critical Watering | MCDC-04B / 10 / 20 / false / 13:00 | No Action |
| D3: rain forecast | MCDC-05A / 39 / 20 / true / 10:00 | Do Not Water | MCDC-05B / 39 / 20 / false / 10:00 | No Action |
| D3: moisture < 40 | MCDC-06A / 39 / 20 / true / 10:00 | Do Not Water | MCDC-06B / 40 / 20 / true / 10:00 | No Action |
| D4: no rain | MCDC-07A / 40 / 26 / false / 10:00 | Light Watering | MCDC-07B / 40 / 26 / true / 10:00 | No Action |
| D4: temperature > 25 | MCDC-08A / 40 / 26 / false / 10:00 | Light Watering | MCDC-08B / 40 / 25 / false / 10:00 | No Action |
| D4: moisture <= 40 | MCDC-09A / 40 / 26 / false / 10:00 | Light Watering | MCDC-09B / 41 / 26 / false / 10:00 | No Action |
| D4a: peak hours | MCDC-10A / 30 / 26 / false / 15:59 | Postpone Watering | MCDC-10B / 30 / 26 / false / 16:00 | Light Watering |
| D4b: moisture < 20 | MCDC-11A / 19 / 26 / false / 10:00 | Heavy Watering | MCDC-11B / 20 / 26 / false / 10:00 | Light Watering |

The pairs cover the six recommendation branches using `peakHours` as a condition where the recommendation branches use it. The peak-hours pairs exercise 11:59/12:00 and 15:59/16:00 independently. No Action is the fallback outcome and has no separate Boolean decision.

---

## 10. Comments

| Set | Cases |
|---|---:|
| Maximum, including invalid combinations | 2,268 |
| Maximum, valid combinations only | 1,008 |
| Each use, including shared invalid cases | 22 |
| Pairwise, including shared invalid cases | 92 |
| Traceability matrix (Annex A.1) | 43 |

- The 14 valid each-use rows reach four recommendations. They miss Critical Watering, Heavy Watering, and Postpone Watering.
- The 84 valid pairwise rows cover all 256 selected value pairs and reach six of the seven recommendations. They miss Light Watering, which requires 20–40% moisture, temperature above 25 °C, no rain, and a time outside peak hours in the same row. Decision coverage reaches it in TC-07, and MC/DC shows how individual conditions change the branch outcome.
- Rule order matters. A later rule is reached only when the earlier rules have evaluated to false.
- The Annex A.1 matrix contains 43 case IDs, including rows with the same inputs, such as TC-09, TC-31, and TC-41. The IDs preserve traceability to Pair 2's existing tests.
- Pair 2 can use the new EU, PW, and INV cases to extend the Step 3 suite. The [Step 3 test plan](doc/testing/step3-plan.md) maps the existing case IDs to their inputs and checks.

---

## Annex

The decision table and case references below support Step 3 traceability.

### A.1 Test design summary matrix

_Test design matrix with all 5 decision table rows covered, including boundary values and edge cases:_

| TC # | Moisture | Temperature | Rain forecast | Time of day | Expected recommendation | Decision row |
|------|----------|-------------|---------------|-------------|------------------------|--------------|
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

### A.2 Decision table

| # | Condition | Output |
|---|---|---|
| 1 | moisture > 60 and temperature < 5 | Emergency Drainage |
| 2 | peak hours and moisture < 10 | Critical Watering |
| 3 | rain forecast and moisture < 40 | Do Not Water |
| 4 | no rain, temperature > 25 and moisture ≤ 40 | a watering: 4a) Postpone Watering in peak hours; 4b) Heavy Watering if moisture < 20; 4c) Light Watering (20 ≤ moisture ≤ 40, Q6) |
| 5 | none of the above | No Action |

### A.3 Variable equivalence class test coverage

| EC Class | Test values | Representative cases listed |
|---|---|---|
| Moisture valid [0,100] | 0, 50, 100 | 3 |
| Moisture invalid | −1, 101 | 2 |
| Temperature finite | −100, 0, 100 | 3 |
| Temperature infinite/NaN | NaN, ±∞ | 3 |
| Rain forecast | true, false | 2 |
| Time of day | 00:00, 12:00, 23:59 | 3 |

Select representatives for each class. Equivalence-class coverage uses representatives of the classes.

### A.4 Suggested test method names (`@DisplayName`)

| Method name | @DisplayName (English) |
|---|---|
| `tcEmergencyDrainage` | "TC03C-01 Emergency Drainage when moisture>60 and temperature<5" |
| `tcCriticalWatering` | "TC03C-02 Critical Watering when peak hours and moisture<10" |
| `tcDoNotWater` | "TC03C-03 Do Not Water when rain forecast and moisture<40" |
| `tcHeavyWatering` | "TC03C-04 Heavy Watering when no rain, temp>25 and moisture<20" |
| `tcLightWatering` | "TC03C-05 Light Watering when no rain, temp>25 and 20≤moisture≤40" |
| `tcPostponeWatering` | "TC03C-06 Postpone Watering when no rain, temp>25 and peak hours" |
| `tcNoAction` | "TC03C-07 No Action in all other cases" |
| `tcInvalidMoistureLow` | "TC03C-08 Constructor: InvalidReadingException if moisture<0" |
| `tcInvalidMoistureHigh` | "TC03C-09 Constructor: InvalidReadingException if moisture>100" |
| `tcInvalidTemperature` | "TC03C-10 Constructor: InvalidReadingException if temperature is NaN/∞" |
| `tcInvalidTime` | "TC03C-11 Constructor: InvalidReadingException if timeOfDay is null" |

### A.5 Complete test values table

| # | Soil moisture | Temperature | Rain forecast | Time of day | Expected recommendation | Decision row | Verified |
|---|---|---|---|---|---|---|---|
| 1 | 80 | 3 | true | 10:00 | Emergency Drainage | 1 | ✓ |
| 2 | 85 | 2 | true | 10:00 | Emergency Drainage | 1 | ✓ |
| 3 | 70 | 4 | true | 10:00 | Emergency Drainage | 1 | ✓ |
| 4 | 80 | 3 | false | 10:00 | Emergency Drainage | 1 | ✓ |
| 5 | 70 | 3 | false | 10:00 | Emergency Drainage | 1 | ✓ |
| 6 | 80 | 26 | false | 10:00 | No Action | 5 | ✓ |
| 7 | 30 | 30 | false | 10:00 | Light Watering | 4c | ✓ |
| 8 | 15 | 30 | false | 10:00 | Heavy Watering | 4b | ✓ |
| 9 | 5 | 3 | true | 13:00 | Critical Watering | 2 | ✓ |
| 10 | 5 | 3 | false | 13:00 | Critical Watering | 2 | ✓ |
| 11 | 5 | 3 | true | 10:00 | Do Not Water | 3 | ✓ |
| 12 | 35 | 30 | true | 13:00 | Do Not Water | 3 | ✓ |
| 13 | 35 | 30 | false | 13:00 | Postpone Watering | 4a | ✓ |
| 14 | 25 | 30 | false | 13:00 | Postpone Watering | 4a | ✓ |
| 15 | 20 | 30 | false | 13:00 | Postpone Watering | 4a | ✓ |
| 16 | 19 | 30 | false | 13:00 | Postpone Watering | 4a | ✓ |
| 17 | 15 | 30 | true | 13:00 | Do Not Water | 3 | ✓ |
| 18 | 80 | 30 | false | 13:00 | No Action | 5 | ✓ |
| 19 | 80 | 30 | true | 13:00 | No Action | 5 | ✓ |
| 20 | 95 | 3 | true | 13:00 | Emergency Drainage | 1 | ✓ |
| 21 | 95 | 6 | true | 13:00 | No Action | 5 | ✓ |
| 22 | 95 | 6 | false | 13:00 | No Action | 5 | ✓ |
| 23 | 45 | 30 | true | 13:00 | No Action | 5 | ✓ |
| 24 | 45 | 30 | false | 13:00 | No Action | 5 | ✓ |
| 25 | 35 | 30 | false | 13:30 | Postpone Watering | 4a | ✓ |
| 26 | 25 | 30 | false | 13:30 | Postpone Watering | 4a | ✓ |
| 27 | 20 | 30 | false | 13:30 | Postpone Watering | 4a | ✓ |
| 28 | 19 | 30 | false | 13:30 | Postpone Watering | 4a | ✓ |
| 29 | 30 | 30 | true | 11:00 | Do Not Water | 3 | ✓ |
| 30 | 30 | 30 | false | 11:00 | Light Watering | 4c | ✓ |
| 31 | 5 | 3 | true | 13:00 | Critical Watering | 2 | ✓ |
| 32 | 10 | 3 | false | 13:00 | No Action | 5 | ✓ |
| 33 | 9 | 3 | false | 13:00 | Critical Watering | 2 | ✓ |
| 34 | 9 | 3 | false | 11:00 | No Action | 5 | ✓ |
| 35 | 95 | 3 | true | 13:30 (peak) | Emergency Drainage | 1 | ✓ |
| 36 | 70 | 3 | true | 13:30 (peak) | Emergency Drainage | 1 | ✓ |
| 37 | 70 | 6 | true | 13:30 (peak) | No Action | 5 | ✓ |
| 38 | 70 | 6 | false | 13:30 (peak) | No Action | 5 | ✓ |
| 39 | 30 | 30 | true | 11:00 (not peak) | Do Not Water | 3 | ✓ |
| 40 | 30 | 30 | false | 11:00 (not peak) | Light Watering | 4c | ✓ |
| 41 | 5 | 3 | true | 13:00 | Critical Watering | 2 | ✓ |
| 42 | 80 | 30 | false | 13:00 | No Action | 5 | ✓ |
| 43 | 80 | 30 | true | 13:00 | No Action | 5 | ✓ |

_(All 43 test cases verified against the decision table from the README. Row numbers correspond to the 5-row decision table.)_

### A.6 PICT verification

PICT 3.7.4 (built from the [official v3.7.4 tag](https://github.com/microsoft/pict/tree/v3.7.4)) produced **85 valid rows** with `pict model.txt /o:2` and the Section 7 model. An independent check compared the pairs present in the output below with the Cartesian product for each of the six variable pairs. It found **256 of 256 pairs**. The 84 AETG rows also cover all 256 pairs.

| Row | Moisture | Temperature | Rain | Time |
|---:|---:|---:|---|---|
| 1 | 19 | 26 | true | 15:59 |
| 2 | 0 | 5 | false | 11:59 |
| 3 | 9 | 5 | true | 23:59 |
| 4 | 100 | 26 | false | 23:59 |
| 5 | 11 | 4 | true | 00:00 |
| 6 | 21 | 5 | true | 16:00 |
| 7 | 59 | 6 | false | 15:59 |
| 8 | 21 | 4 | false | 12:00 |
| 9 | 61 | 5 | true | 12:00 |
| 10 | 10 | 26 | true | 11:59 |
| 11 | 100 | 5 | false | 00:00 |
| 12 | 9 | 6 | false | 16:00 |
| 13 | 10 | 25 | false | 16:00 |
| 14 | 60 | 6 | true | 12:00 |
| 15 | 59 | 24 | true | 16:00 |
| 16 | 61 | 24 | false | 15:59 |
| 17 | 61 | 4 | true | 16:00 |
| 18 | 9 | 25 | true | 15:59 |
| 19 | 0 | 6 | true | 23:59 |
| 20 | 11 | 24 | false | 11:59 |
| 21 | 10 | 6 | false | 00:00 |
| 22 | 9 | 26 | false | 00:00 |
| 23 | 61 | 25 | false | 11:59 |
| 24 | 41 | 6 | true | 11:59 |
| 25 | 20 | 4 | false | 11:59 |
| 26 | 20 | 25 | true | 12:00 |
| 27 | 19 | 24 | false | 23:59 |
| 28 | 20 | 24 | true | 00:00 |
| 29 | 21 | 6 | true | 11:59 |
| 30 | 39 | 24 | true | 12:00 |
| 31 | 10 | 5 | true | 15:59 |
| 32 | 40 | 26 | false | 16:00 |
| 33 | 41 | 25 | false | 23:59 |
| 34 | 0 | 25 | true | 00:00 |
| 35 | 41 | 4 | false | 16:00 |
| 36 | 20 | 6 | true | 15:59 |
| 37 | 60 | 5 | false | 11:59 |
| 38 | 9 | 24 | false | 12:00 |
| 39 | 20 | 4 | true | 23:59 |
| 40 | 61 | 6 | false | 00:00 |
| 41 | 11 | 5 | false | 12:00 |
| 42 | 100 | 4 | true | 15:59 |
| 43 | 60 | 24 | false | 16:00 |
| 44 | 11 | 6 | true | 16:00 |
| 45 | 41 | 24 | false | 12:00 |
| 46 | 39 | 25 | false | 00:00 |
| 47 | 19 | 4 | false | 16:00 |
| 48 | 11 | 25 | false | 23:59 |
| 49 | 10 | 4 | false | 12:00 |
| 50 | 60 | 26 | false | 23:59 |
| 51 | 10 | 24 | true | 23:59 |
| 52 | 39 | 5 | true | 23:59 |
| 53 | 40 | 6 | true | 11:59 |
| 54 | 41 | 5 | false | 15:59 |
| 55 | 59 | 4 | false | 00:00 |
| 56 | 19 | 6 | false | 00:00 |
| 57 | 40 | 5 | false | 23:59 |
| 58 | 60 | 4 | false | 15:59 |
| 59 | 21 | 26 | true | 15:59 |
| 60 | 21 | 25 | true | 23:59 |
| 61 | 0 | 24 | true | 15:59 |
| 62 | 9 | 4 | true | 11:59 |
| 63 | 39 | 4 | true | 11:59 |
| 64 | 19 | 5 | true | 11:59 |
| 65 | 0 | 26 | false | 12:00 |
| 66 | 20 | 5 | false | 16:00 |
| 67 | 20 | 26 | false | 11:59 |
| 68 | 21 | 24 | false | 00:00 |
| 69 | 100 | 24 | false | 16:00 |
| 70 | 39 | 26 | true | 15:59 |
| 71 | 100 | 25 | false | 12:00 |
| 72 | 39 | 6 | true | 16:00 |
| 73 | 41 | 26 | true | 00:00 |
| 74 | 59 | 26 | false | 12:00 |
| 75 | 11 | 26 | true | 15:59 |
| 76 | 100 | 6 | false | 11:59 |
| 77 | 61 | 26 | false | 23:59 |
| 78 | 60 | 25 | true | 00:00 |
| 79 | 40 | 24 | true | 00:00 |
| 80 | 0 | 4 | true | 16:00 |
| 81 | 40 | 25 | true | 15:59 |
| 82 | 59 | 25 | false | 23:59 |
| 83 | 40 | 4 | true | 12:00 |
| 84 | 19 | 25 | true | 12:00 |
| 85 | 59 | 5 | true | 11:59 |
