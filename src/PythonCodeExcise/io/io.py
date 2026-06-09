
# 1. python or script find the file *.c and return total of files

# 2. get ip, dns and print
from fileinput import filename
from inspect import getfile
import subprocess

# with open("/etc/resolv.conf") as f:
#     for line in f:
#         print(line.strip())
# import socket

# import socket
# def get_local_ip():
#     s = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
#     try:
#         # Just a trick to get your IP without sending anything
#         s.connect(("8.8.8.8", 80))
#         ip = s.getsockname()[0]
#     except:
#         ip = "Unavailable"
#     finally:
#         s.close()
#     return ip

# print("Local IP Address:", get_local_ip())


# 3. list dir, current working dir,  tmp.c is existing?
import os

from attr import asdict, dataclass
print(os.getcwd())

file = os.path.dirname(__file__)
print(os.listdir(file))

path = os.path.join(file, "data.json")
print(os.path.isfile(path))

# 4. Read file1.c and read data.json
path1 = os.path.join(file, "file1.c")
with open(path1) as f:
    for line in f:
        print(line.strip())
    
import json
data = ""
with open(path) as f:
    data = json.load(f)
print(data)

# 5. read json and sort desc asc, sort age and name
# import unittest
# import json, os
# class TestJson(unittest.TestCase):
    
#     def testJsonValid(self):
#         path = os.path.dirname(__file__)
#         pathname = os.path.join(path, "data.json")
#         with open(pathname) as f:
#             data = json.load(f)
        
#         expectData = [
#                 {"name": "allen", "age": 20},
#                 {"name": "david", "age": 10},
#                 {"name": "jack", "age": 60},
#                 {"name": "bob", "age": 60}
#             ]
#         self.assertEqual(expectData, data)
        
# 6. current time and time format 26/08/2025 - 13:22:36
from datetime import datetime, timedelta
print(datetime.now())
now = datetime.now()
yesterday = now - timedelta(days=1)
print(now.strftime("%d/%m/%Y - %H:%M:%S"))

# 7. covert object to json string
# data = {"name": "Wales", "age": 30}

# 8. Reading from data.json and covert to a class
    
    