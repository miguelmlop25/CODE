def is_valid_decimal(number):
    return all(char.isdigit() for char in number)

def decimal_to_binary(decimal_number):
    binary_result = ""
    while decimal_number > 0:
        remainder = decimal_number % 2
        binary_result = str(remainder) + binary_result
        decimal_number //= 2
    return binary_result

def decimal_to_octal(decimal_number):
    octal_result = ""
    while decimal_number > 0:
        remainder = decimal_number % 8
        octal_result = str(remainder) + octal_result
        decimal_number //= 8
    return octal_result

def decimal_to_hexadecimal(decimal_number):
    hexadecimal_chars = "0123456789ABCDEF"
    hexadecimal_result = ""
    while decimal_number > 0:
        remainder = decimal_number % 16
        hexadecimal_result = hexadecimal_chars[remainder] + hexadecimal_result
        decimal_number //= 16
    return hexadecimal_result

def main():
    decimal_input = input("Ingresa un número decimal: ")
    
    if not is_valid_decimal(decimal_input):
        print("Por favor, ingresa un número decimal válido.")
        return
    
    decimal_number = int(decimal_input)
    
    binary = decimal_to_binary(decimal_number)
    octal = decimal_to_octal(decimal_number)
    hexadecimal = decimal_to_hexadecimal(decimal_number)
    
    print(f"Binario: {binary}")
    print(f"Octal: {octal}")
    print(f"Hexadecimal: {hexadecimal}")

if __name__ == "__main__":
    main()
