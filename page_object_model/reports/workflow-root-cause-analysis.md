# Workflow UI test failure: root-cause analysis

## Affected run

- Workflow: **Build and test**, run [#1](https://github.com/abhinayav611/Git-Demo/actions/runs/50482736172)
- Branch: `learning`
- Result: build succeeded; Selenium UI tests failed
- Test summary: 2 setup failures, 4 skipped test/configuration steps

## Symptom

Both TestNG tests failed in `BaseClass.preConditions` before navigating to the CRM. The failure occurred on the call to `driver.manage().window().maximize()`:
`Base.BaseClass.preConditions(BaseClass.java:31)` in the failing run.

```text
unknown error: JavaScript code failed
from unknown command: 'Runtime.evaluate' wasn't found
Command: maximizeCurrentWindow
Session info: chrome=159.0.8154.58
Selenium: 4.40.0
```

The Maven build and test compilation completed successfully. The login and lead-creation test bodies did not run; this was not a CRM login or lead-creation failure.

## Root cause

The browser setup invoked ChromeDriver's `maximizeCurrentWindow` command. On the Chrome 159 runner, that command attempted to use the DevTools `Runtime.evaluate` method, which the browser endpoint rejected. Selenium also logged that it had no CDP implementation matching Chrome 159. Both test setups hit the same initialization failure, so TestNG skipped their test bodies.

## Fix

- Removed the WebDriver `window().maximize()` call.
- Set the viewport when Chrome starts with `--window-size=1920,1080`, avoiding the failing maximize command.
- Marked `@AfterMethod` as `alwaysRun = true` so cleanup and a final screenshot are attempted when setup fails.
- Updated the workflow report generator to include failed test messages, the first Java source frame, a root-cause diagnosis, and a suggested resolution in the Actions run summary.

## Verification

The original run logs and Surefire artifact confirmed the same `maximizeCurrentWindow` failure in both `preConditions` calls. After the fix, the local Maven/TestNG run passed both UI tests on Chrome 159. A new GitHub-hosted Linux run is still required to verify the fix on that runner.
