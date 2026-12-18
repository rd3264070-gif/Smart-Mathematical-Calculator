
#include <iostream>
#include <thread>
#include <chrono>
#include <iomanip>
#include <cstdlib>
using namespace std;

int main()
{
    // Console Design
    system("color 0B");
    system("title Smart Mathematical Calculator");

    // Welcome Screen
    cout << "\n\n";
    cout << "========================================\n";
    cout << "                                        \n";
    cout << "             WELCOME TO                 \n";
    cout << "                                        \n";
    cout << "       SMART MATHEMATICAL CALCULATOR    \n";
    cout << "                                        \n";
    cout << "========================================\n\n";

    cout << "       LOADING APPLICATION...\n";
    cout << "       Please wait...\n";

    // Loading Delay
    this_thread::sleep_for(chrono::seconds(1));

    // Clear Screen
    system("cls");

    // Main Screen
    cout << "========================================\n";
    cout << "       SMART MATHEMATICAL CALCULATOR    \n";
    cout << "========================================\n\n";

    cout << " Welcome to your smart calculator!\n\n";
    cout << " Version: 1.0\n";
    cout << " Application: Mathematical Calculator\n\n";

    cout << "----------------------------------------\n\n";

    float a, b;

    cout << " Enter the First Number: ";
    cin >> a;

    cout << "\n Enter the Second Number: ";
    cin >> b;

    cout << "\n----------------------------------------\n";
    cout << "             CALCULATION RESULTS         \n";
    cout << "----------------------------------------\n\n";

    cout << fixed << setprecision(2);

    cout << " Addition       = " << (a + b) << endl;
    cout << " Subtraction    = " << (a - b) << endl;
    cout << " Multiplication = " << (a * b) << endl;

    if (b != 0)
    {
        cout << " Division       = " << (a / b) << endl;
    }
    else
    {
        cout << " Division       = Cannot divide by zero\n";
    }

    cout << "\n----------------------------------------\n";

    cout << "\n Thank you for using our calculator!\n";

    cout << "\n Press Enter to close...";

    cin.ignore();
    cin.get();

    return 0;
}
