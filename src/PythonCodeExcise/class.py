# from __future__ import annotations
from abc import abstractmethod
from dataclasses import dataclass
from operator import itemgetter
import queue
from sys import exception
from tkinter.font import names



data = [('c',3),('b',1),('a',2)]
print(sorted(data,key=lambda x: x[1]))

# question: print sorted age using itemgetter
wang = {"name": "wang", "age": 30}
lee = {"name": "lee", "age": 10}
data = [wang, lee]

print([p["age"] for p in data])

# question: print sorted age using attrgetter
class Person:
    def __init__(self, name, age):
        self.name = name
        self.age = age
        
'''
sony
reverse array
'''

'''
sony
class Plan:
    name: str #e.g., "premium_plus" 
    price: float #e.g., 9.99
{ name: "premium_plus", price: 8.99 } →> Premium Plus ($8.99) - Trial Available 
{ name: "vip", price: 9.99 } →> Vip ($9.99)

// Trial IS available when price is less than or equal to $10
// Trial is NOT available for "vip" named plans
Follow up: print 小數點位數 10.0 or 10.00 or 10.000
"Format a float number to 2 decimal places using format()"
// Test case: null, string, int, float
'''
@dataclass # python 3.7
class Plan:
    name: str #e.g., "premium_plus" 
    price: float #e.g., 9.99
    
    def getData(self)-> str:
        names = self.name.split("_")
        resName = ' '.join(n.capitalize() for n in names)
        resName += f" (${format(self.price,".2f")})"
        
        if self.price < 10.0 and names[0].lower() != "vip":
            resName +=  " - Trial Available"
        return resName
    
import unittest
class testPlan(unittest.TestCase):
    def testValidData(self):
        userData = { "name": "premium_plus", "price": 8.99 }
        plan = Plan(userData["name"], userData["price"])
        self.assertEqual(plan.getData(), "Premium Plus ($8.99) - Trial Available")
        # print(plan.getData())    
    
# if __name__ == "__main__":
#     unittest.main()
    
"""
CrowdStrike
 # check QueryRequest uni duplicated, if yes don't add to store
 # ascending QueryRequest and return smallest QueryRequest by servity and remove it
"""
class QueryRequest:
    def __init__(self, uni: str, servity: float, data: str):
        pass
        
class QueryCreate:
    def __init__(self):
        pass
    def put(self, queryRequest : QueryRequest)-> bool:    # check QueryRequest uni duplicated, if yes don't add to store
        return True
            
    def getNext(self):                            # ascending QueryRequest and return smallest QueryRequest by servity and remove it
        pass

        
'''
# Design a RateLimiter class that allows a user to make at most N requests total.
# Once the limit is reached, any additional requests should be rejected.
# public class RateLimiter {
#    public RateLimiter(int maxRequests);
#    public boolean allowRequest(String userId);
# }
# Behavior:
# Each user has their own independent request count.
# Once a user exceeds maxRequests, all future requests should return false.
# You do not need to consider time windows or resetting limits.

# RateLimiter rl = new RateLimiter(2);
# rl.allowRequest("wales"); // true wales 2
# rl.allowRequest("wales"); // true
# rl.allowRequest("wales"); // false
# rl.allowRequest("usha"); // true usha
# rl.allowRequest("usha"); // true
# rl.allowRequest("usha"); // false

# Asked n user comming in tomorrow
# Add unique id
# Add Queue
# user1 = 2
# user2 = 2

'''
""" 
set a class, initial a set store {name: count}, 
if user count is 0 then return False
else user count -- return True
"""
from collections import defaultdict
class RateLimiter:
    def __init__(self, count):
        self.count = count
        self.hashmap = defaultdict(int)
    def allowRequest(self, name: str)-> bool:
        try: 
            
            if not name in self.hashmap: # initial the count
                if self.count > 0:
                    self.hashmap[name] = self.count - 1
                    return True
            else:
                if self.hashmap[name] > 0:
                    self.hashmap[name] -= 1
                    return True
                
            return False
        except (ValueError,TypeError) as e:
            print(f"ValueError: {e}")
            return False
        except Exception as e:
            print(f"Exception: {e}")
            return False
            
    
if __name__ == "__main__":
    rl = RateLimiter(-1)
    print(rl.allowRequest({}))
    print(rl.allowRequest("wales"))
    print(rl.allowRequest("wales"))
    print(rl.allowRequest("wales"))
    print(rl.allowRequest("usha"))
    print(rl.allowRequest("usha"))
    print(rl.allowRequest("usha"))
        
        
        



'''
You are given two lists:

originalsStorage: a list of integers representing the original storage size required by each file.
refactoredStorage: a list of integers representing the refactored (optimized) storage size for the same files.

Each file must be stored using either its original or refactored storage size. 
You must process files one by one in order of increasing original storage size.
At each step (i.e., for each file), you must decide whether to store it using its original or refactored size, 
under the following rule:

The chosen size for the current file must be greater than or equal to the current cycle value.
After storing the file, the cycle is updated to the size you just used (either original or refactored).
Return the final value of the cycle after all files are processed.

'''

"""
Students in a class are asked to stand in ascending order according to their heights for the annual class photograph. 
Determine the number of students not currently standing in their correct positions.
Example
height = [1, 1, 3, 3, 4, 1]
The 3 students indicated in red at indices 2, 4 and 5, are not in the right positions. The correct positions are [1, 1, 1, 3, 3, 4]. Return 3.
Function Description
Complete the function countStudents in the editor below.
countStudents has the following parameterS):
int height[n]: an array of heights in the order the students are standing
Returns:
int: the number of students not standing in the correct positions.
Constraints
• 1 ≤n≤ 105
• 1 ≤ height[i] ≤ 109
"""



"""
There is a shop with old-style cash registers.
Rather than scanning items and pulling the price from a database, the price of each item is typed in manually. This method sometimes leads to errors.
Given a list of items and their correct prices, compare the prices to those entered when each item was sold. Determine the number of errors in selling prices.
Example
products = ['eggs, 'milk', 'cheese']
productPrices = [2.89, 3.29, 5.79]
productSold = ['eggs', 'eggs', 'cheese, 'milk]
soldPrice = [2.89, 2.99, 5.97, 3.29].

Price
Product Actual Expected Error
eggs    2.89    2.89
eggs    2.99    2.89    1
cheese  5.97    5.79    1
milk    3.29    3.29

The second sale of eggs has a wrong price, as does the sale of cheese. There are 2 errors in pricing.
Function Description
Complete the function priceCheck in the editor below.
priceCheck has the following parameters):
string products(n]: each products[i] is the name of an item for sale
string productPrices(n): each productPrices(i] is
"""

"""
1. Design a Parking Lot System
Problem:
Design classes to represent a parking lot with different vehicle types (Car, Motorcycle, Truck), 
parking spots, and gates. The system should:
Allow vehicles to enter and exit.
Track available spots by vehicle type.
Prevent overfilling the lot.
Key points:
Use inheritance for vehicle types.
Manage spot availability with class attributes/methods.
"""
"""
2. Implement a URL Shortener
Problem:
Design a class that converts long URLs to short URLs and can also retrieve the original long URL from the short version.
Features:
shorten(url: str) -> str
restore(short_url: str) -> str
Handle collisions efficiently.
"""
"""
3. LRU Cache Implementation
Problem:
Design a class for an LRU (Least Recently Used) cache with methods:
get(key): returns value if key exists, else -1.
put(key, value): inserts or updates the key-value pair.
Constraints:
Operations should be O(1).
Use a combination of a doubly linked list and hashmap.
"""