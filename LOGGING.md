// IDOMA REINHARD
//CIS/SWE/24/008

# Logging as a debugging aid

`lab.Cart` uses `java.util.logging`:

- `FINE` records normal debugging details such as the item and quantity.
- `WARNING` records a low-stock problem.
- A logger lets you filter messages by level and send them to configured handlers.
- `FINE` uses a supplier, so the message is built only when that level is enabled.

`System.out.println` always writes to the console. It has no log level or built-in filtering, so temporary debug prints can clutter output and are easy to leave enabled.

Logging can be better than a breakpoint when:

- **The program is in production:** a debugger may not be available, but configured logs can be collected.
- **The bug depends on timing:** a breakpoint pauses execution and can hide race conditions or timing problems. Logging does not stop at each event, though logging itself still has some cost.
- **A loop runs thousands of times:** logs can record selected events or summaries without manually stepping through every iteration. Keep high-volume details at `FINE` or sample them; avoid logging every iteration at `INFO`.

Run the cart logging checks from `EX10` in PowerShell:

```powershell
$out = Join-Path $env:TEMP 'ex10-tests'
$sources = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -d $out $sources
java -cp $out lab.CartTest
```
