package pages;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class BasePage {
    public abstract void uniquePageIdentifierIsDisplayed();
    public static Logger log = LogManager.getLogger();
}
