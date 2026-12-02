# Testing Notes – Tutorial 8

1.What I tested: In `DigitalProductTest` I checked that a price can't be negative and that a discount only works between 0% and 20%. I also tested right on the edges, 0 and 0.20, and just outside them, -0.01 and 0.21. In `ProductServiceTest` I tested every service method, including what happens when a product exists and when it doesn't. In `InMemoryProductRepositoryTest` I checked that saving gives a product an id, that looking up a missing id returns nothing, and that delete really removes the product.

2.Why I used a fake repository: In `ProductServiceTest` I used Mockito to make a fake repository. That way, if a test fails, I know the problem is in `ProductService` and not in how the data is stored. It also keeps the tests fast because Spring doesn't have to start.

3.Coverage: `ProductService` now has 100% line coverage. At first it was 60% because `findByName` and `getAllSummaries` had no tests, so I added `shouldFindProductsByName` and `shouldReturnSummaryForEachProduct`. My tests also found two real bugs: `setPrice` allowed negative prices and `applyDiscount` accepted any rate. I added checks to fix both.
