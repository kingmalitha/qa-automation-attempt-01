# SPA (Single Page Application) Testing Strategy

## Overview
Since this is an Angular SPA where navigation happens without URL changes, we need a different approach than traditional multi-page applications.

## Key Principles

### 1. Component/Page Identification by Elements (Not URLs)
- **Traditional**: Verify page by checking URL (`driver.getCurrentUrl()`)
- **SPA Approach**: Verify page/component by checking for unique identifying elements

### 2. Navigation Verification
- Wait for target component's unique elements to appear
- Wait for source component's elements to disappear (optional, for better reliability)
- Use explicit waits for component transitions

### 3. State Management
- Components may load dynamically
- Use Angular-specific selectors when possible (e.g., `[ng-component]`, component-specific attributes)
- Wait for Angular to finish rendering (check for `ng-version` attribute or use JavaScript execution)

## Implementation Strategy

### Page Object Model for SPA

Each "page" in SPA terms is actually a **component**. Structure them the same way:

```java
// TradingComponent.java (not TradingPage.java)
public class TradingComponent extends BasePage {
    
    // Unique identifier element that appears ONLY when this component is active
    @FindBy(css = "[data-component='trading']")
    private WebElement tradingComponentIdentifier;
    
    // Other elements...
    
    // Method to verify this component is currently displayed
    public boolean isComponentDisplayed() {
        return isElementVisible(tradingComponentIdentifier);
    }
    
    // Method to wait for component to load
    public void waitForComponentToLoad() {
        waitForComponentVisibility(tradingComponentIdentifier);
    }
}
```

### Navigation Pattern

Instead of:
```java
// ❌ BAD - Won't work in SPA
driver.get("http://app.com/trading");
String currentUrl = driver.getCurrentUrl(); // Always same URL!
```

Use:
```java
// ✅ GOOD - Works in SPA
loginPage.clickTradingMenu();
tradingComponent.waitForComponentToLoad();
assert tradingComponent.isComponentDisplayed();
```

### Step Definitions for SPA

```gherkin
# Instead of URL-based navigation
Given user navigates to trading page
# This should trigger component change, not URL change

# Implementation
@Given("user navigates to trading page")
public void userNavigatesToTradingPage() {
    // Click menu/navigation that loads trading component
    commonElements.clickTradingMenu();
    // Wait for trading component to be visible
    tradingComponent.waitForComponentToLoad();
    // Verify component is displayed
    assert tradingComponent.isComponentDisplayed();
}
```

## Best Practices

### 1. Use Data Attributes for Component Identification
Ask developers to add `data-component` or `data-page` attributes:

```html
<!-- Angular Component Template -->
<div data-component="trading" class="trading-container">
  <!-- Trading component content -->
</div>
```

### 2. Wait for Angular to Finish Rendering
```java
// Wait for Angular to be ready
public void waitForAngularReady() {
    ((JavascriptExecutor) driver).executeAsyncScript(
        "var callback = arguments[arguments.length - 1];" +
        "if (window.angular) {" +
        "  angular.element(document.body).injector().get('$browser').notifyWhenNoOutstandingRequests(callback);" +
        "} else { callback(); }"
    );
}
```

### 3. Component State Verification
- Use unique text content
- Use component-specific CSS classes
- Use Angular component selectors
- Check for loading spinners to disappear

### 4. Handle Dynamic Content
- Always use explicit waits
- Wait for specific elements, not generic ones
- Check for loading states before interacting

## Common Patterns

### Pattern 1: Component Navigation
```java
public void navigateToTradingComponent() {
    click(navigationMenu);
    waitForComponentVisibility(tradingComponentIdentifier);
    waitForAngularReady(); // Optional but recommended
}
```

### Pattern 2: Verify Component Loaded
```java
public boolean isComponentLoaded() {
    try {
        waitForComponentVisibility(componentIdentifier, 5);
        return true;
    } catch (TimeoutException e) {
        return false;
    }
}
```

### Pattern 3: Wait for Component Transition
```java
public void waitForComponentTransition(WebElement oldComponent, WebElement newComponent) {
    // Wait for old component to disappear
    waitForElementInvisibility(oldComponent);
    // Wait for new component to appear
    waitForComponentVisibility(newComponent);
}
```

## Component Identification Strategies

### Strategy 1: Data Attributes (Recommended)
```java
@FindBy(css = "[data-component='trading']")
private WebElement tradingComponent;
```

### Strategy 2: Unique Text Content
```java
@FindBy(xpath = "//h1[text()='Trading Dashboard']")
private WebElement tradingHeader;
```

### Strategy 3: Component-Specific Classes
```java
@FindBy(css = ".trading-container")
private WebElement tradingContainer;
```

### Strategy 4: Angular Component Selectors
```java
@FindBy(css = "app-trading")
private WebElement tradingComponent;
```

## Testing Checklist

- [ ] Each component has a unique identifier element
- [ ] Navigation methods wait for component to load
- [ ] Verification methods check for component visibility
- [ ] Explicit waits are used for all component transitions
- [ ] Loading states are handled properly
- [ ] No reliance on URL changes for navigation verification
