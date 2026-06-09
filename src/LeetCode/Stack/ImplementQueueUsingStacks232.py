class MyQueue:
    stack = None
    swap = None

    def __init__(self):
        self.stack = []
        self.swap = []
        

    def push(self, x: int) -> None:
        while self.stack:
            self.swap.append(self.stack.pop())
        self.stack.append(x)
        while self.swap:
            self.stack.append(self.swap.pop())

    def pop(self) -> int:
        return self.stack.pop()
        

    def peek(self) -> int:
        x = self.stack[-1]
        return x
        

    def empty(self) -> bool:
        if len(self.stack) == 0:
            return True
        else:
            return False

        


# Your MyQueue object will be instantiated and called as such:
# obj = MyQueue()
# obj.push(x)
# param_2 = obj.pop()
# param_3 = obj.peek()
# param_4 = obj.empty()