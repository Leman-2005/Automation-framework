# AutomationExercise Final Project

Java, Maven, Selenium WebDriver, TestNG və RestAssured əsasında hazırlanmış UI və REST API test avtomatlaşdırma layihəsi.

## Project Structure
- `src/test/java/base` — `BaseTest` (`@BeforeMethod` / `@AfterMethod`, driver və explicit wait)
- `src/test/java/pages` — POM sinifləri (`HomePage`, `LoginPage`, `SignupPage`, `ProductsPage`, `BasePage`)
- `src/test/java/ui` — UI testləri (`LoginTest`, `LogoutTest`, `CartTest` və s.)
- `src/test/java/api` — REST API testləri (`AuthApiTest`, `ProductsApiTest`)
- `src/test/java/utils` — test datası və köməkçi utilitlər (`TestDataUtil`)
- `screenshots/` — test nəticələrinin ekran görüntüləri

## TestNG Highlights
- **Page Object Model (POM):** Naviqasiya və element əməliyyatları `pages` siniflərində toplanıb.
- **`@DataProvider`:** `LoginTest` daxilində `invalidLoginData` vasitəsilə birdən çox yanlış login kombinasiyası data-driven yoxlanılır.
- **`SoftAssert`:** `ProductsApiTest` daxilində `verifyGetAllProductsList` sorğusunda HTTP status, JSON `responseCode` və `products` siyahısı yoxlamaları `SoftAssert` + `softAssert.assertAll()` ilə toplanıb.
- **Groups & Suite:** Testlər `ui`, `api`, `smoke`, `regression` qruplarına bölünüb və `testng.xml` üzərindən idarə olunur.


## How to Run Tests
- **Tam suite (`testng.xml`):** IntelliJ IDEA-da `testng.xml` üzərindən sağ klik → **Run** (UI və API paketləri ardıcıl icra olunur).
- **Ayrı-ayrı testlər / paketlər:** `ui` və ya `api` paketindəki sinifləri ayrıca run etmək olar.


## Known Issues / Flaky Behavior
Tam `testng.xml` ilə icra zamanı bəzi testlər xarici amillərə görə (məsələn, saytdakı Google reklam iframe-i / `aswift` overlay və ya müvəqqəti şəbəkə/cavab gecikməsi) `fail` ola bilir. Bu hallarda həmin test ayrıca run edildikdə nəticəsi yoxlanılır.

## Test Screenshots

### UI Tests
- **CartTest:** ![CartTest](screenshots/uitests/CartTest.png)
- **LoginTest:** ![LoginTest](screenshots/uitests/LoginTest.png)
- **LogoutTest:** ![LogoutTest](screenshots/uitests/LogoutTest.png)
- **CategoryFilterTest:** ![CategoryFilterTest](screenshots/uitests/CategoryFilterTest.png)
- **ExistingEmailRegisterTest:** ![ExistingEmailRegisterTest](screenshots/uitests/ExistingEmailRegisterTest.png)
- **ProductQuantityTest:** ![ProductQuantityTest](screenshots/uitests/ProductQuantityTest.png)
- **ProductReviewTest:** ![ProductReviewTest](screenshots/uitests/ProductReviewTest.png)
- **SearchProductTest:** ![SearchProductTest](screenshots/uitests/SearchProductTest.png)
- **RegisterTest:** ![RegisterTest](screenshots/uitests/RegisterTest.png)

### API Tests
- **AuthApiTest:** ![AuthApiTest](screenshots/apitests/AuthApiTest.png)
- **ProductsApiTest:** ![ProductsApiTest](screenshots/apitests/ProductsApiTest.png)