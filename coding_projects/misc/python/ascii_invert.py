#Just a small program that takes a string and inverts ascii values and prints (ABC becomes ZYX), and also prints a reversed string (ABC becomes XYZ)
#Made cause I had idea of what the opposite of a word was, and I thought this was a funny way to do it
#Could this be simplified? Of course, I made it more in-depth and complex than needed as a fun experiment in some areas I am not as comfortable in 
#(namely sending lists to and from functions)
#Sample i/o:

#HELLO
#Flipped ASCII string:
#SVOOL
#Reversed and Flipped ASCII string:
#LOOVS

#Ergo, LOOVS is the complete opposite of HELLO (Based on this program's logic, not gramatically)


def get_ascii(string):
    string = string.upper()
    ascii_code = []
    for char in string:
        ascii_code.append(ord(char))
    return ascii_code

def flip_number(number):
        low = 65
        high = 90
        mid_low = 77
        mid_high = 78

        if low <= number <= mid_low:
            flipped_number = high - number + 65
        elif high >= number >= mid_high:
            flipped_number = low - number + 90
        elif number == 32:
            flipped_number = 32
        else: flipped_number = 63

        return chr(flipped_number)

def assemble_string(ascii_code):
    assembled_lst = []
    for i in range(len(ascii_code)):
        flipped_number = flip_number(ascii_code[i])
        assembled_lst.append(flipped_number)


    return ''.join(assembled_lst)

def main():

    user_input = input("Enter a string: ")
    ascii_code = get_ascii(user_input)
    flipped_string = assemble_string(ascii_code)

    print('*' * 10)
    print("Flipped ASCII string:")
    print(flipped_string)
    print('*' * 10)
    print("Reversed and Flipped ASCII string:")
    print(flipped_string[::-1])
    print('*' * 10)

main()
