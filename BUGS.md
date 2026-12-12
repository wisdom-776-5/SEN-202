// IDOMA REINHARD
//CIS/SWE/24/008

# Bug Bash Reports

Run the regression suite from `EX10` in PowerShell:

```powershell
$out = Join-Path $env:TEMP 'ex10-bugbash-test'
$sources = Get-ChildItem 'src' -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d $out $sources
java -cp $out bugbash.BugBashTest
```

## Bug #1: Off-by-one loop

**Symptom:** The sum omits the last array element.

**Reproduction steps / input:** Run `sumIncludesLastElement` with `[1, 2, 3]`; expected `6`.

**Hypothesis:** The loop exits before visiting the final valid index.

**Evidence (breakpoint, watch, log line):** Seeded regression output: `expected 6, got 3`. At the loop condition, watch values were `index=2`, `length=3`; `2 < length - 1` is false.

**Root cause:** The loop bound used `index < values.length - 1`.

**Fix (commit hash):** `8fe6c55` — include the last value in the loop.

**Regression test:** `sumIncludesLastElement`.

## Bug #2: Integer-division truncation

**Symptom:** An average with a fractional part is truncated.

**Reproduction steps / input:** Run `averagePreservesFraction` with total `5` and count `2`; expected `2.5`.

**Hypothesis:** The division occurs as integer arithmetic before conversion to `double`.

**Evidence (breakpoint, watch, log line):** Seeded regression output: `expected 2.5, got 2.0`. At the return expression, watch values were `total=5`, `count=2`, and integer division produced `2`.

**Root cause:** Both operands were `int` in `total / count`.

**Fix (commit hash):** `d1a050e` — convert the numerator to `double` before division.

**Regression test:** `averagePreservesFraction`.

## Bug #3: Unchecked map lookup

**Symptom:** Looking up a missing name throws `NullPointerException`.

**Reproduction steps / input:** Run `missingMapEntryHasFallback` with an empty map and key `"missing"`; expected `"UNKNOWN"`.

**Hypothesis:** The missing lookup returns `null`, which is dereferenced.

**Evidence (breakpoint, watch, log line):** Seeded regression output: `NullPointerException: Cannot invoke "String.toUpperCase(...)" because the return value of "Map.get(Object)" is null`. The watch on `names.get("missing")` was `null`.

**Root cause:** The lookup result was passed directly to `toUpperCase` without handling an absent value.

**Fix (commit hash):** `8615546` — return `"UNKNOWN"` when the lookup has no value.

**Regression test:** `missingMapEntryHasFallback`.

## Bug #4: String comparison uses `==`

**Symptom:** A string containing `"admin"` may receive the guest greeting.

**Reproduction steps / input:** Run `equalStringValuesMatch` with `new String("admin")`; expected `"Welcome, admin"`.

**Hypothesis:** The comparison checks whether both references point to the same object, not whether their contents match.

**Evidence (breakpoint, watch, log line):** Seeded regression output: `expected "Welcome, admin", got "Welcome, guest"`. With the reproduction input, `name.equals("admin")` was `true`, while `name == "admin"` was `false`.

**Root cause:** The conditional used reference equality (`==`) for string contents.

**Fix (commit hash):** `264635d` — compare values using `"admin".equals(name)`.

**Regression test:** `equalStringValuesMatch`.

## Bug #5: Array aliasing

**Symptom:** Replacing the first value in a returned array also changes the caller's input.

**Reproduction steps / input:** Run `replacingFirstValueDoesNotMutateInput` with input `[4, 5]` and replacement `9`; expect result `[9, 5]` and unchanged input `[4, 5]`.

**Hypothesis:** The result and input variables refer to the same array.

**Evidence (breakpoint, watch, log line):** Seeded regression output: `expected [4, 5], got [9, 5]` for the original input. The watch `input == result` was `true`.

**Root cause:** The result variable was assigned the input reference instead of a copy.

**Fix (commit hash):** `767d234` — copy the array before replacing its first value.

**Regression test:** `replacingFirstValueDoesNotMutateInput`.
