import time
from selenium import webdriver
from selenium.webdriver.common.by import By
from selenium.webdriver.common.action_chains import ActionChains
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC

class WebHandle:
    def __init__(self):
        self.driver = webdriver.Chrome()
        self.wait = WebDriverWait(self.driver, 10)
        
    def getWeb(self):
        # self.driver.get("https://www.selenium.dev/selenium/web/web-form.html")
        self.driver.get("https://thetwotigers.ca/")
        title = self.driver.title
        print(title)
        self.driver.implicitly_wait(0.5)
                
        shopLink = self.driver.find_element(By.LINK_TEXT,"Shop all")
        shopLink.click()
        self.wait.until(EC.element_to_be_clickable((
            By.XPATH, "//p[text()='Cola Hard Candy X 12 Packs']"
        ))).click()
        self.wait.until(EC.presence_of_element_located((By.TAG_NAME, "body")))
        # self.driver.execute_script("window.scrollTo(0, document.body.scrollHeight); ")
        last_height = self.driver.execute_script("return document.body.scrollHeight")

        while True:
            # Scroll to bottom
            self.driver.execute_script("window.scrollTo(0, document.body.scrollHeight);")
            time.sleep(2)  # Wait for page to load new content

            # Calculate new scroll height
            new_height = self.driver.execute_script("return document.body.scrollHeight")

            if new_height == last_height:
                break  # No more content to load
            last_height = new_height
        
        review_title = self.wait.until(EC.presence_of_element_located((
            By.XPATH, "//b[contains(@class,'jdgm-rev__title') and normalize-space()='Good cola candy']"
        )))
        print(review_title.text)
      # Get the ancestor review container div
        review_block = review_title.find_element(By.XPATH, "./ancestor::div[contains(@class,'jdgm-rev__content')]")
        # Extract review body text
        body = review_block.find_element(By.CLASS_NAME, "jdgm-rev__body").text

        print(body)
        self.driver.save_screenshot("tmp.png")
        self.driver.quit()
        
    
    
if __name__ == "__main__":
    web = WebHandle()
    web.getWeb()

# from selenium import webdriver
# from selenium.webdriver.common.by import By

# driver = webdriver.Chrome()

# driver.get("https://www.selenium.dev/selenium/web/web-form.html")

# title = driver.title

# driver.implicitly_wait(0.5)

# text_box = driver.find_element(by=By.NAME, value="my-text")
# submit_button = driver.find_element(by=By.CSS_SELECTOR, value="button")

# text_box.send_keys("Selenium")
# submit_button.click()

# message = driver.find_element(by=By.ID, value="message")
# text = message.text

# driver.quit()
