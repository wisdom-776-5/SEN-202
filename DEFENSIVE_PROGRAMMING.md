// IDOMA REINHARD
//CIS/SWE/24/008

# Defensive programming and assertions

Use an exception when a caller gives invalid input. The public methods in
`DefensiveProgrammingExamples` reject null or empty arrays and negative
factorials with `IllegalArgumentException`.

Use `assert` for an internal rule that should always hold if the program is
correct. The average must stay between the smallest and largest input values,
the factorial result must stay positive, and a copied array must not be the
same object as the input.

Assertions are off by default. Compile the sources from `EX10`, then run the
checks with assertions enabled:

```powershell
$out = Join-Path $env:TEMP 'ex10-tests'
$sources = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d $out $sources
java -ea -cp $out lab.DefensiveProgrammingTest
```

`-ea` enables the internal checks. Do not use assertions to validate data
provided by callers; use exceptions for that.
