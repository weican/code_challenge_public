import socket
import select

class TCPClient:
    def __init__(self, ip="192.168.1.10", port=1000, timeout=5):
        self.ip = ip
        self.port = port
        self.timeout = timeout
        self.connection = None

    def connect(self):
        if self.connection: # existing connection
            self.connection.close()
        try:
            self.connection = socket.socket(socket.AF_INET, socket.SOCK_STREAM)
            self.connection.settimeout(self.timeout)
            self.connection.connect((self.ip, self.port))
            print(f"Connected to {self.ip}:{self.port}")
            return True
        except socket.error as e:
            print(f"Connection failed... {e}")
            self.connection = None
            return False

    def receive(self, buffer_size=1024):
        if not self.connection:
            print("No active connection")
            return None
        try:
            # Use select to check if data is available
            ready = select.select([self.connection], [], [], 5)
            if not ready[0]:
                print("Receive timeout or no data available")
                return None
            msg = self.connection.recv(buffer_size)
            return msg.decode('utf-8')
        except socket.error as e:
            print(f"Receive failed: {e}")
            return None
    def close(self):
        if self.connection:
            self.connection.close()
            self.connection = None
        
    