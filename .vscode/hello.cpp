#include <iostream>
#include <vector>
#include <string>

using namespace std;
struct Stud{
    string name;
    int age;
    int id;
    int grade;
    string date_adm;
};
    
Stud createStudent(){
    Stud s;
        
    cout<< "Enter name:\n";
    cin.ignore();
    getline(cin,s.name);
        
    cout<<"Enter age:\n";
    cin>>s.age;
        
    cout<<"Enter student ID number\n";
    cin>>s.id;
        
    cout<<"Enter date of admission(e.g.07-08-2025)\n";
    cin>>s.date_adm;
        
    return s;
};
int main(){
    
    vector<Stud> students;

    cout<<"Welcome to The Riara University App.\nHere you can access your student\ninformation.\n";
    
    cout<<"Please choose an option on the menu:\n1. Add Student\n2. Display all students\n3. Seach Student\n4. Exit\n";
    
    int choice;
    cin >> choice;
    switch(choice){
        
        case 1:{
        Stud newstudent = createStudent();
        students.push_back(newstudent);
        break;
        }
        
        case 2:{
        cout << "\nAll Students\n";
        for(const Stud &s : students){
            cout << "Name:"<<s.name<<endl;}
        break;
        }
        
        
        case 3: {
            string searchname;
            cout << "Enter name to search: ";
            cin.ignore();
            getline(cin, searchname);
            
            bool found = false;
            for(const Stud &s : students){
                if(s.name == searchname){
                    
                
                cout << "Found:" <<s.name << endl;
                cout <<"ID:"<<s.id<<endl;
                cout <<"Age:"<<s.age << endl;
                cout << "Admission date :"<< s.date_adm<< endl;
                found=true;
                break;
                }
            }
            if(!found){
                cout << "Student not found!\n";
            }
        }
        }    
    return 0;
}
