#include <iostream>
#include <string>
#include <vector>
using namespace std;

int main() {
    string name, admissionNo, course, date, phone;
    int numUnits;

    // Get basic student info
    cout << "Enter your full name: ";
    getline(cin, name);

    cout << "Enter your admission number: ";
    getline(cin, admissionNo);

    cout << "Enter your course: ";
    getline(cin, course);

    cout << "Enter your date of admission (e.g., 12/09/2025): ";
    getline(cin, date);

    cout << "Enter your phone number: ";
    getline(cin, phone);

    // Units and grades
    cout << "How many units are you taking? ";
    cin >> numUnits;
ñ 
    // consume leftover newline
    cin.ignore();

    vector<string> units(numUnits);
    vector<string> grades(numUnits);

    for (int i = 0; i < numUnits; i++) {
        cout << "\nEnter the name of unit " << i + 1 << ": ";
        getline(cin, units[i]);

        cout << "Enter the grade you got in " << units[i] << ": ";
        getline(cin, grades[i]);
    }

    // Display summary
    cout << "\n\n========== STUDENT DETAILS ==========\n";
    cout << "Name: " << name << endl;
    cout << "Admission Number: " << admissionNo << endl;
    cout << "Course: " << course << endl;
    cout << "Date of Admission: " << date << endl;
    cout << "Phone Number: " << phone << endl;

    cout << "\n---------- Units & Grades ----------\n";
    for (int i = 0; i < numUnits; i++) {
        cout << i + 1 << ". " << units[i] << " — Grade: " << grades[i] << endl;
    }

    cout << "====================================\n";

    return 0;
}
