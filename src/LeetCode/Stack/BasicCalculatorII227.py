
def calculate(s: str) -> int:
    stack = []
    # string to list

    num = 0
    pre_op = '+'
    s += '+'
    for c in s:
        if c.isdigit():
            num = num * 10 + int(c)
        elif c == ' ':
            pass
        else:
            if pre_op == '+':
                stack.append(num)
            elif pre_op == '-':
                stack.append(-num)
            elif pre_op == '*':
                op = stack.pop()
                stack.append(op * num)
            elif pre_op == '/':
                op = stack.pop()
                stack.append(math.trunc(op/num))
            num = 0
            pre_op = c
    
    return sum(stack)
    
    

c = calculate("3+2*2")
print(c)
