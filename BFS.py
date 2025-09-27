
# from collections import deque

# def bfs(graph, start):
#     visited = set()           
#     queue = deque([start])    
    
#     while queue:
#         node = queue.popleft()  
#         if node not in visited:
#             print(node, end=" ")    
#             visited.add(node)     
            
            
#             for neighbor in graph[node]:
#                 if neighbor not in visited:
#                     queue.append(neighbor)

# graph = {
#     'A': ['B', 'C'],
#     'B': ['D', 'E'],
#     'C': ['F'],
#     'D': [],
#     'E': ['F'],
#     'F': []
# }

# bfs(graph, 'A')

import numpy as np
arr=[1,2,3,]
print(arr)

a=[{1,2,3},{4,5,6},{7,8,9}]
print(a)