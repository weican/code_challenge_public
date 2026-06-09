import requests


class BankAcount:
    def __init__(self, init_balance):
        if init_balance < 0:
            raise ValueError("Error negative")
        self.balance = init_balance
    def deposit(self, amount):
        if amount < 0:
            raise ValueError("deposit error")
        self.balance += amount
        return self.balance
    def withdraw(self, amount):
        if amount < 0:
            raise ValueError("withdraw error")
        self.balance -= amount
        return self.balance
    def get_interset_rate(self):
        url = "https://api.example.com/interest_rate"
        res = requests.get(url)
        if res.status_code == 200:
            return res.json().get("rate")
        else:
            return Exception("Failed to get rate") 
        