# Local test execution and security review

**Date:** 2026-12-19  
**Result:** Passed

## Test execution

The Maven/TestNG suite was run locally from an isolated copy of the project, leaving the repository's build output untouched.

| Item | Result |
|---|---|
| Java | Eclipse Temurin 21.0.13.1 |
| Maven | 3.9.9 |
| Browser | Google Chrome 159.0.8154.60 |
| Build | Success |
| Test cases | 2 passed, 0 failed, 0 errors, 0 skipped |
| Screenshots | 18 captured across both test cases |
| Duration | 48.384 seconds total; tests took 26.73 seconds |

Both `Testcases.TC_001_Login.login` and `Testcases.TC_002_CreateLead.CreateLead` passed. The lead-creation test created a lead in the public demo CRM.

### Screenshots

**Login**

- [Initial page](./local-run-screenshots/login-01-initial-page.png)
- [Username entered](./local-run-screenshots/login-02-username-entered.png)
- [Password entered](./local-run-screenshots/login-03-password-entered.png)
- [Login submitted](./local-run-screenshots/login-04-login-submitted.png)
- [Final passed state](./local-run-screenshots/login-05-final-passed.png)

**Create lead**

- [Initial page](./local-run-screenshots/CreateLead-01-initial-page.png)
- [Username entered](./local-run-screenshots/CreateLead-02-username-entered.png)
- [Password entered](./local-run-screenshots/CreateLead-03-password-entered.png)
- [Login submitted](./local-run-screenshots/CreateLead-04-login-submitted.png)
- [CRM opened](./local-run-screenshots/CreateLead-05-crm-opened.png)
- [Leads opened](./local-run-screenshots/CreateLead-06-leads-opened.png)
- [Create Lead opened](./local-run-screenshots/CreateLead-07-create-lead-opened.png)
- [Company entered](./local-run-screenshots/CreateLead-08-company-entered.png)
- [First name entered](./local-run-screenshots/CreateLead-09-first-name-entered.png)
- [Last name entered](./local-run-screenshots/CreateLead-10-last-name-entered.png)
- [Lead created](./local-run-screenshots/CreateLead-11-lead-created.png)
- [Lead verified](./local-run-screenshots/CreateLead-12-lead-verified.png)
- [Final passed state](./local-run-screenshots/CreateLead-13-final-passed.png)

## Root-cause fix verification

The earlier GitHub run failed during setup because `window().maximize()` caused ChromeDriver to issue `maximizeCurrentWindow`, which failed with `Runtime.evaluate` not found on Chrome 159. The fix sets `--window-size=1920,1080` when Chrome starts and removes the maximize command. The local run passed with Chrome 159, confirming that this setup failure is resolved in the tested environment.

Selenium still logs that it has no matching CDP implementation for Chrome 159. This did not affect the tests, which use WebDriver commands and do not call CDP APIs.

## Security review

The repository security review covered the workflow and related Selenium test implementation. No actionable vulnerabilities were identified in that scope.

| # | Severity | File | Lines | Vulnerability | Confidence |
|---|----------|------|-------|---------------|------------|
| — | — | — | — | No actionable vulnerabilities found in the reviewed scope | — |

This is a scoped code review, not a penetration test of the external CRM or a full third-party dependency audit.

## Verification limits

This run validated the Maven/TestNG tests on local Windows/Chrome. The GitHub-hosted Linux workflow still needs a fresh run after these changes are pushed.
