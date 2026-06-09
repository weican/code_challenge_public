import requests

class APIClient:
    def __init__(self, base_url):
        self.base_url = base_url.rstrip("/")

    def get_person(self, person_id):
        url = f"{self.base_url}/person/{person_id}"
        response = requests.get(url, timeout=5)
        response.raise_for_status()
        return response.json()


"""
from os import pread
import unittest
from unittest.mock import patch
from api_client import APIClient

class TestAPIClient(unittest.TestCase):

    @patch("api_client.requests.get")
    def test_get_person(self, mock_get):
        # Mock API JSON response
        mock_get.return_value.status_code = 200
        mock_get.return_value.json.return_value = {
            "name": "allen",
            "age": 20
        }

        client = APIClient("https://api.example.com")
        person = client.get_person(1)
        print(person)
        self.assertEqual(person["name"], "allen")
        self.assertEqual(person["age"], 20)
        
        mock_get.assert_called_once_with(
            "https://api.example.com/person/1", timeout=5
        )

if __name__ == "__main__":
    unittest.main()

"""