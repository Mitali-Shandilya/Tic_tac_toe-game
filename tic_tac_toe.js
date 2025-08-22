let board=Array(9).fill(null);
let xIsNext=true;
let moves=0;
let gameOver=false;

const gameBoard=document.getElementById('game-board');
const gameStatus= document.getElementById('game-status');
const resetButton = document.getElementById('reset-button');

const winningLines=[
    [0,1,2],[3,4,5],[6,7,8],
    [0, 3, 6], [1, 4, 7], [2, 5, 8],
    [0, 4, 8], [2, 4, 6]
];

function renderBoard() {
    gameBoard.innerHTML = '';
    board.forEach((value, i) => {
        const button = document.createElement('button');
        button.classList.add('grid-cell'); 
        button.textContent = value || ''; 
        button.dataset.index = i; 
        button.addEventListener('click', () => handleClick(i));
        gameBoard.appendChild(button);
    });
}

function handleClick(i) {
    // If game is over or square is already filled, do nothing
    if (gameOver || board[i]) {
        return;
    }
    board[i]=xIsNext?'X':'O';
    moves++;

    const winner = calculateWinner(board);
    if (winner) {
        gameStatus.textContent = 'Winner: ' + winner;
        gameOver = true;
    } else if (moves === 9) { // Check for a draw
        gameStatus.textContent = "It's a Draw!";
        gameOver = true;
    } else {
        xIsNext = !xIsNext; // Switch player
        gameStatus.textContent = 'Next player: ' + (xIsNext ? 'X' : 'O');
    }
    renderBoard();
}
function calculateWinner(currentBoard) {
    for (let i = 0; i < winningLines.length; i++) {
        const [a, b, c] = winningLines[i];
        if (
            currentBoard[a] &&
            currentBoard[a] === currentBoard[b] &&
            currentBoard[a] === currentBoard[c]
        ) {
            return currentBoard[a]; // Return 'X' or 'O'
        }
    }
    return null;
}
function resetGame() {
    board = Array(9).fill(null);
    xIsNext = true;
    moves = 0;
    gameOver = false;
    gameStatus.textContent = 'Next player: X';
    renderBoard();
}
resetButton.addEventListener('click', resetGame);
document.addEventListener('DOMContentLoaded', renderBoard);