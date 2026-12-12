// IDOMA REINHARD
//CIS/SWE/24/008

# Boundary-value test table

This table is the test plan; no test code has been written yet.

| Method | Input | Category | Expected |
|---|---|---|---|
| `isLeapYear` | `2024` | normal (leap year) | `true` |
| `isLeapYear` | `2023` | normal (common year) | `false` |
| `isLeapYear` | `1900` | boundary (century, not leap) | `false` |
| `isLeapYear` | `2000` | boundary (century, leap) | `true` |
| `isLeapYear` | `0` | invalid (years must be positive) | `IllegalArgumentException` |
| `isLeapYear` | `-1` | invalid (years must be positive) | `IllegalArgumentException` |
| `daysInMonth` | `(1, false)` | normal (31-day month) | `31` |
| `daysInMonth` | `(4, false)` | normal (30-day month) | `30` |
| `daysInMonth` | `(2, false)` | boundary (February, common year) | `28` |
| `daysInMonth` | `(2, true)` | boundary (February, leap year) | `29` |
| `daysInMonth` | `(13, false)` | invalid (month above range) | `IllegalArgumentException` |
| `daysInMonth` | `(0, false)` | invalid (month below range) | `IllegalArgumentException` |
| `binarySearch` | `([2, 4, 6, 8, 10], 6)` | normal (middle element found) | index `2` |
| `binarySearch` | `([2, 4, 6, 8, 10], 7)` | normal (target absent) | `-1` |
| `binarySearch` | `([], 7)` | boundary (empty array) | `-1` |
| `binarySearch` | `([4], 4)` | boundary (single-element hit) | index `0` |
| `binarySearch` | `([4], 7)` | boundary (single-element miss) | `-1` |
| `binarySearch` | `(null, 7)` | invalid (null array) | `NullPointerException` |

Assumptions for the invalid cases: calendar years must be positive; invalid
month numbers fail with `IllegalArgumentException`; and `binarySearch` requires
a non-null array sorted in ascending order. The expected null-array exception
is explicit rather than a silent `-1`.
