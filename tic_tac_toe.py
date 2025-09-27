import random

# Initialize Board
def initialize_board():
    return [["-" for _ in range(3)] for _ in range(3)]

# Display Board
def display_board(board):
    for row in board:
        print(" ".join(row))
    print()

# Check if player wins
def check_win(board, player):
    # Check rows
    for row in board:
        if all(cell == player for cell in row):
            return True

    # Check columns
    for col in range(3):
        if all(board[row][col] == player for row in range(3)):
            return True

    # Check diagonals
    if board[0][0] == player and board[1][1] == player and board[2][2] == player:
        return True
    if board[0][2] == player and board[1][1] == player and board[2][0] == player:
        return True

    return False

# Check if board is full (draw)
def check_draw(board):
    for row in board:
        if "-" in row:
            return False
    return True

# Player Move
def player_move(board, player):
    while True:
        try:
            move = input(f"Player {player}, enter your move as 'row,col' (0-2 for both): ")
            row, col = map(int, move.split(","))
            if 0 <= row < 3 and 0 <= col < 3 and board[row][col] == "-":
                board[row][col] = player
                break
            else:
                print("Invalid move. Try again.")
        except:
            print("Invalid input format. Use row,col (e.g., 1,2).")

# Main Game Loop
def play_tic_tac_toe():
    board = initialize_board()
    current_player = random.choice(["X", "O"])  # Randomly select first player
    print(f"Player {current_player} starts the game!\n")

    while True:
        display_board(board)
        player_move(board, current_player)

        if check_win(board, current_player):
            display_board(board)
            print(f"Player {current_player} wins! 🎉")
            break

        if check_draw(board):
            display_board(board)
            print("It's a draw! 🤝")
            break

        # Switch player
        current_player = "O" if current_player == "X" else "X"

# Start the game
if __name__ == "__main__":
    play_tic_tac_toe()
