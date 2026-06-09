import unittest
from unittest.mock import patch

from BankAccount import BankAcount
 
class TestBankAccount(unittest.TestCase):
    def setUp(self):
        self.account = BankAcount(100)
        
    def tearDown(self):
        print('tearDown')
        
    def test_create_bankaccount(self):
        self.assertIsInstance(self.account, BankAcount)
         
        with self.assertRaises(ValueError):
            BankAcount(-100)
            
    def test_deposit(self):
        
        self.account.deposit(50)
        self.assertEqual (self.account.balance, 150, msg = "it should be 150")
        
    def test_withdraw(self):
        
        self.account.withdraw(10)
        self.assertEqual(self.account.balance, 90, msg = "it should be 90")
        
    def test_get_interset_rate(self):
        with patch('BankAccount.requests.get') as mock_get:
            mock_get.return_value.status_code = 200
            mock_get.return_value.json.return_value = {'rate': 0.4}
            interest = self.account.get_interset_rate()
            self.assertEqual(interest,0.4)
            
                 
         
if __name__ == "__main__":
    unittest.main()