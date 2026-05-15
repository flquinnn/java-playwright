package org.example.pages;

import com.microsoft.playwright.Page;
import org.example.base.BasePage;

public class EcommerceInsightPage extends BasePage {
    private static final String Examples          = "//li[@role='treeitem']//div[normalize-space(.)='Examples']";
    private static final String Ecommerce    = "//div[normalize-space(text())='E-commerce Insights']";
    private static final String DeeperDive    = "//h2[text()='Deeper Dive']";
    private static final String WidgetTotalOrder = "//div[@data-testid='chart-container']//*[local-name()='path' and @fill='#227FD2' and @stroke-linejoin='bevel']";
    private static final String TooltipPieChart      = "//div[@data-testid='echarts-tooltip']//tbody//td[text()='Widget']/following-sibling::td[1]";
    private static final String CategoryFilter        = "//button[@aria-label='Product Category']";
    private static final String Filter          = "//li[.//span[text()='Widget']]//input[@type='checkbox']";
    private static final String CheckboxSelectAll    = "//div[text()='Chọn tất cả']";
    private static final String UpdateFilter      = "//span[normalize-space(.)='Cập nhật bộ lọc']/ancestor::button";
    private static final String RevenuePerQuarter    = "//div[@data-testid='scalar-container']/span/h1";
    private static final String RevenueGoal           = "//div[@data-testid='progress-bar']/preceding-sibling::div//div[text()]";
    private static final String TotalOrder            = "//div[@data-testid='scalar-container']/div/h1";
    private static final String Q22026Point          = "(//div[@data-testid='chart-container']//*[local-name()='svg']//*[local-name()='path' and @fill='#7172AD'])[5]";
    private static final String TooltipQ2             = "//div[@data-testid='echarts-tooltip']//div[text()='Q2 2026']/following-sibling::div//td[text()='%s']/following-sibling::td[@class='g3M5f hrOS9']";
    private static final String TotalOrderWidget     = "//*[local-name()='text' and text()='Tổng']/preceding-sibling::*[local-name()='text' and @text-anchor='middle']";
    public EcommerceInsightPage(Page page) {
        super(page);
    }

    public void clickExample() {
        click(Examples);
    }

    public void clickEcommerceInsights() {
        click(Ecommerce);
    }

    public void scrollToDeepDive() {
        page.locator(DeeperDive).scrollIntoViewIfNeeded();
    }
    public void scrollReturn(){
        page.keyboard().press("Home");
    }

    public void hoverOnWidgetTotalOrders() {
        hover(WidgetTotalOrder);
    }

    public String getTooltipText() {
        return getText(TooltipPieChart);
    }

    public void filterByCategory() {
        click(CategoryFilter);
        click(CheckboxSelectAll);
        click(Filter);
        click(UpdateFilter);
        page.waitForLoadState();
    }

    public String getRevenuePerQuarter() {
        return getText(RevenuePerQuarter);
    }

    public String getRevenueGoal(){
        return getText(RevenueGoal);
    }

    public String getTotalOrders(){
        return getText(TotalOrder);
    }

    public void hoverQ2_2026(){
        hover(Q22026Point);
        page.waitForTimeout(900);
    }

    public String getTooltipTextQ2(String Name){
        String optionXpath = String.format(TooltipQ2,Name);
        return getText(optionXpath);
    }

    public String getWidgetTotalOrder(){
        return page.locator(TotalOrderWidget).textContent();
    }
}
