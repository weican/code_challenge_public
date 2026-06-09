# pytest -s test_app.py
# 1. get from flask /greet
# 2. get from flask /greet?name=Allen
# 3. get json back from https://httpbin.org/get"


# import requests
# from app import app # what is it?


# def test_greet():
#     client = app.test_client()  # what is test_client
#     res = client.get("/greet")
#     assert res.status_code == 200
#     assert res.data.decode() == "Hello user"
    
    
# def test_httpbin():
#     res = requests.get("https://httpbin.org/get")
#     assert res.status_code == 200
#     data = res.json()
#     print(data['url'])
#     assert "url" in data
    
    
# import unittest
# import requests
# from app import app

# class TestApi(unittest.TestCase):
#     def setUp(self):
#         self.app = app.test_client()
        
#     def testApi(self):
#         response = self.app.get("/greet?name=allen")
#         self.assertEqual(response.status_code, 200)
#         self.assertEqual(response.get_data(as_text=True), "Hello allen")
        
        
# if __name__ == "__main__":
#     unittest.main()
