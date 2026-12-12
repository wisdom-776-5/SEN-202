// IDOMA REINHARD
//CIS/SWE/24/008

# Reading the null-name stack trace

1. Start at the top: `Greeter.greet` line 14 is where Java tried to use `name.length()`.
2. The message says `name` was null.
3. Read the next line, `OrderService.confirm` line 52. It called `greet`, so check the name passed there.
4. Read the next line, `App.main` line 9. It called `confirm`, so trace the name back to the app input.

In this example, a customer name is required. `OrderService.confirm` checks it at the service boundary and gives a clear error for a missing or blank name. `Greeter.greet` also uses `Objects.requireNonNull` with a message, so direct calls fail clearly too. Use `Optional` only if a missing name is a valid result the caller should handle.

From `EX10`, compile the sources and run the example:

```powershell
javac -d out (Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName })
java -cp out lab.App Amina
java -cp out lab.StackTraceTest
```

The tests check valid input, missing input, and the helpful error messages.
