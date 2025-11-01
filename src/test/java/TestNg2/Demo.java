package TestNg2;

	import org.openqa.selenium.By;
	import org.openqa.selenium.WebElement;
	import org.testng.Assert;
	import org.testng.annotations.Test;

	public class Demo extends SwagLabs {

	    // -------------- LOGIN  ----------------

	    @Test(groups = {"smoke", "functional"})
	    public void loginWithValidCredentials() {
	        driver.findElement(By.id("user-name")).sendKeys("standard_user");
	        driver.findElement(By.id("password")).sendKeys("secret_sauce");
	        driver.findElement(By.id("login-button")).click();
	        Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"), "After login should go to inventory page");
	    }

	    @Test(groups = {"regression"})
	    public void loginWithInvalidUsername() {
	        driver.findElement(By.id("user-name")).sendKeys("invalid_user");
	        driver.findElement(By.id("password")).sendKeys("secret_sauce");
	        driver.findElement(By.id("login-button")).click();
	        Assert.assertTrue(driver.findElement(By.cssSelector("h3[data-test='error']")).isDisplayed(), "Error should appear");
	    }

	    @Test(groups = {"regression"})
	    public void loginWithInvalidPassword() {
	        driver.findElement(By.id("user-name")).sendKeys("standard_user");
	        driver.findElement(By.id("password")).sendKeys("wrong_password");
	        driver.findElement(By.id("login-button")).click();
	        Assert.assertTrue(driver.findElement(By.cssSelector("h3[data-test='error']")).isDisplayed(), "Error should appear");
	    }

	    @Test(groups = {"regression"})
	    public void loginEmptyUsernamePassword() {
	        driver.findElement(By.id("login-button")).click();
	        Assert.assertTrue(driver.findElement(By.cssSelector("h3[data-test='error']")).isDisplayed(), "Error should appear");
	    }

	    @Test(groups = {"functional"})
	    public void lockedOutUserCannotLogin() {
	        driver.findElement(By.id("user-name")).sendKeys("locked_out_user");
	        driver.findElement(By.id("password")).sendKeys("secret_sauce");
	        driver.findElement(By.id("login-button")).click();
	        Assert.assertTrue(driver.findElement(By.cssSelector("h3[data-test='error']")).getText().contains("locked out"), "Should show locked out message");
	    }

	    // -------------- INVENTORY PRODUCTS ----------------

	    @Test(groups = {"smoke"})
	    public void inventoryPageShowsProducts() {
	        loginWithValidCredentials();
	        Assert.assertTrue(driver.findElement(By.className("inventory_list")).isDisplayed(), "Product inventory list should display");
	    }

	    @Test(groups = {"functional"})
	    public void productDetailsOpenCorrectly() {
	        loginWithValidCredentials();
	        driver.findElement(By.cssSelector(".inventory_item:first-child .inventory_item_name")).click();
	        Assert.assertTrue(driver.findElement(By.className("inventory_details_name")).isDisplayed(), "Product detail should show");
	    }

	    @Test(groups = {"regression"})
	    public void productSortLowToHigh() {
	        loginWithValidCredentials();
	        WebElement sortDropdown = driver.findElement(By.className("product_sort_container"));
	        sortDropdown.sendKeys("Price (low to high)");
	        // Optional: verify sorting
	    }

	    @Test(groups = {"functional"})
	    public void addSingleProductToCart() {
	        loginWithValidCredentials();
	        driver.findElement(By.cssSelector(".inventory_item:first-child button")).click();
	        Assert.assertEquals(driver.findElement(By.className("shopping_cart_badge")).getText(), "1", "Cart badge should show count 1");
	    }

	    @Test(groups = {"regression"})
	    public void addMultipleProductsToCart() {
	        loginWithValidCredentials();
	        driver.findElement(By.cssSelector(".inventory_item:nth-child(1) button")).click();
	        driver.findElement(By.cssSelector(".inventory_item:nth-child(2) button")).click();
	        Assert.assertEquals(driver.findElement(By.className("shopping_cart_badge")).getText(), "2", "Cart badge should show count 2");
	    }

	    @Test(groups = {"functional"})
	    public void removeProductFromCart() {
	        loginWithValidCredentials();
	        addSingleProductToCart();
	        driver.findElement(By.cssSelector(".inventory_item:first-child button")).click();
	        boolean badgePresent = driver.findElements(By.className("shopping_cart_badge")).size() > 0;
	        Assert.assertFalse(badgePresent, "Cart badge should disappear after removal");
	    }

	    @Test(groups = {"sanity"})
	    public void cartPageShowsItems() {
	        loginWithValidCredentials();
	        addMultipleProductsToCart();
	        driver.findElement(By.className("shopping_cart_link")).click();
	        Assert.assertTrue(driver.findElement(By.className("cart_list")).isDisplayed(), "Cart page should show list of items");
	    }

	    // -------------- CHECKOUT FLOW ----------------

	    @Test(groups = {"functional"})
	    public void checkoutFailsIfFirstNameMissing() {
	        loginWithValidCredentials();
	        addSingleProductToCart();
	        driver.findElement(By.className("shopping_cart_link")).click();
	        driver.findElement(By.id("checkout")).click();
	        driver.findElement(By.id("last-name")).sendKeys("Last");
	        driver.findElement(By.id("postal-code")).sendKeys("12345");
	        driver.findElement(By.id("continue")).click();
	        Assert.assertTrue(driver.findElement(By.cssSelector("h3[data-test='error']")).isDisplayed(), "Missing first name error");
	    }

	    @Test(groups = {"functional"})
	    public void checkoutFailsIfLastNameMissing() {
	        loginWithValidCredentials();
	        addSingleProductToCart();
	        driver.findElement(By.className("shopping_cart_link")).click();
	        driver.findElement(By.id("checkout")).click();
	        driver.findElement(By.id("first-name")).sendKeys("First");
	        driver.findElement(By.id("postal-code")).sendKeys("12345");
	        driver.findElement(By.id("continue")).click();
	        Assert.assertTrue(driver.findElement(By.cssSelector("h3[data-test='error']")).isDisplayed(), "Missing last name error");
	    }

	    @Test(groups = {"functional"})
	    public void checkoutFailsIfPostalCodeMissing() {
	        loginWithValidCredentials();
	        addSingleProductToCart();
	        driver.findElement(By.className("shopping_cart_link")).click();
	        driver.findElement(By.id("checkout")).click();
	        driver.findElement(By.id("first-name")).sendKeys("First");
	        driver.findElement(By.id("last-name")).sendKeys("Last");
	        driver.findElement(By.id("continue")).click();
	        Assert.assertTrue(driver.findElement(By.cssSelector("h3[data-test='error']")).isDisplayed(), "Missing postal code error");
	    }

	    @Test(groups = {"smoke"})
	    public void completeCheckoutSuccess() {
	        loginWithValidCredentials();
	        addSingleProductToCart();
	        driver.findElement(By.className("shopping_cart_link")).click();
	        driver.findElement(By.id("checkout")).click();
	        driver.findElement(By.id("first-name")).sendKeys("First");
	        driver.findElement(By.id("last-name")).sendKeys("Last");
	        driver.findElement(By.id("postal-code")).sendKeys("12345");
	        driver.findElement(By.id("continue")).click();
	        driver.findElement(By.id("finish")).click();
	        Assert.assertTrue(driver.findElement(By.className("complete-header")).getText().contains("THANK YOU"), "Thank you message should appear");
	    }

	    @Test(groups = {"regression"})
	    public void backButtonFromCheckoutOverviewWorks() {
	        loginWithValidCredentials();
	        addSingleProductToCart();
	        driver.findElement(By.className("shopping_cart_link")).click();
	        driver.findElement(By.id("checkout")).click();
	        driver.findElement(By.id("first-name")).sendKeys("First");
	        driver.findElement(By.id("last-name")).sendKeys("Last");
	        driver.findElement(By.id("postal-code")).sendKeys("12345");
	        driver.findElement(By.id("continue")).click();
	        driver.findElement(By.id("cancel")).click();
	        Assert.assertTrue(driver.getCurrentUrl().contains("cart.html"), "Cancel should go back to cart");
	    }

	    @Test(groups = {"functional"})
	    public void logoutAfterLogin() {
	        loginWithValidCredentials();
	        driver.findElement(By.id("react-burger-menu-btn")).click();
	        driver.findElement(By.id("logout_sidebar_link")).click();
	        Assert.assertTrue(driver.getCurrentUrl().endsWith("saucedemo.com/"), "Should return to login page after logout");
	    }
	}


