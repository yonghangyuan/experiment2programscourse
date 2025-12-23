def matrix_multiply(matrix1, matrix2):
    # Handle empty matrices
    if not matrix1 or not matrix2 or not matrix1[0] or not matrix2[0]:
        return []
    
    # Check dimensions
    rows1 = len(matrix1)
    cols1 = len(matrix1[0])
    rows2 = len(matrix2)
    cols2 = len(matrix2[0])
    
    if cols1 != rows2:
        return []  # Invalid dimensions
    
    # Initialize result matrix
    result = [[0 for _ in range(cols2)] for _ in range(rows1)]
    
    # Matrix multiplication with nested loops
    for i in range(rows1):
        for j in range(cols2):
            for k in range(cols1):
                result[i][j] += matrix1[i][k] * matrix2[k][j]
    
    return result

# Test cases
def test_matrix_multiply():
    # Test case 1
    matrix1 = [[1, 2], [3, 4]]
    matrix2 = [[5, 6], [7, 8]]
    result1 = matrix_multiply(matrix1, matrix2)
    print("Test 1:", result1)
    assert result1 == [[19, 22], [43, 50]]
    
    # Test case 2
    matrix3 = [[1, 2, 3], [4, 5, 6]]
    matrix4 = [[7, 8], [9, 10], [11, 12]]
    result2 = matrix_multiply(matrix3, matrix4)
    print("Test 2:", result2)
    assert result2 == [[58, 64], [139, 154]]
    
    # Test case 3
    matrix5 = [[1]]
    matrix6 = [[2]]
    result3 = matrix_multiply(matrix5, matrix6)
    print("Test 3:", result3)
    assert result3 == [[2]]
    
    print("All tests passed!")

if __name__ == "__main__":
    test_matrix_multiply()
