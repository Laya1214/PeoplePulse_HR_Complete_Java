# Test Plan

PeoplePulse HR covers OrangeHRM UI and DummyJSON Users API.

| ID | Layer | Scenario |
|---|---|---|
| UI-01 | Selenium | Valid admin login |
| UI-02 | Selenium | Invalid password |
| UI-03 | Selenium | Empty login required validation |
| UI-04 | Selenium | Dashboard route and heading |
| UI-05 | Selenium | Logout |
| UI-06 | Selenium | PIM navigation |
| UI-07 | Selenium | Employee search |
| UI-08 | Selenium | Reset search |
| UI-09 | Selenium | Add employee control |
| UI-10 | Selenium | Leave navigation |
| API-01 | REST Assured | GET users |
| API-02 | REST Assured | GET user by ID |
| API-03 | REST Assured | Search users |
| API-04 | REST Assured | Limit users |
| API-05 | REST Assured | Data-driven lookup for IDs 1,2,3 |
| API-06 | REST Assured | Unknown user 404 |
| API-07 | REST Assured | POST user |
| API-08 | REST Assured | PUT user |
| API-09 | REST Assured | DELETE user |
| API-10 | REST Assured | Required response fields |

Total: 20 named scenarios plus three data-provider executions. Public demo services may change; record environment failures separately.
