/**
 * 
 */
/**
 * 
 */
module Canarytestcase {
	requires io.github.bonigarcia.webdrivermanager;
	requires org.seleniumhq.selenium.api;
	requires org.seleniumhq.selenium.chrome_driver;
	requires org.seleniumhq.selenium.edge_driver;
	requires org.seleniumhq.selenium.support;
	requires org.apache.httpcomponents.core5.httpcore5;
	opens Prakashpractice to org.seleniumhq.selenium.support;
}