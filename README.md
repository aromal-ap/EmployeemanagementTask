
# Employee Management System

Spring boot application to manage employee and departments.


## Tech Stack

**IDE:** Eclipse

**Backend:** Spring boot

**ORM:** Spring Data Jpa

**Build Tool:** Maven

**Language:** Java

**API Testing:** Postman

## API Reference

### 1) Employee API's
#### Create Employee

```http
  POST /ems/employees
```

| Method | Endpoint | Description |
| :-------- | :------- | :------------------------- |
| `POST` | `/api/employees` | Ceate a new Employee |

#### Update employee

```http
  PATCH /ems/employees/${id}
```

| Method | Endpoint | Description |
| :-------- | :------- | :-------------------------------- |
| `PATCH`      | `/ems/employees/${id}` | Update employee details |

#### Update employee department

```http
  PUT /{employeeId}/department/{departmentId}
```

| Method | Endpoint | Description |
| :-------- | :------- | :-------------------------------- |
| `PUT`      | `/{employeeId}/department/{departmentId}` | Update employee department |

#### Get employees list
```http
  GET /ems/employees?page={pageNumber}
```

| Method | Endpoint | Description |
| :-------- | :------- | :-------------------------------- |
| `GET` | `/ems/employees?page={pageNumber}` | Get paginated list of employees |

#### Get employees and their id
```http
  GET /ems/employees/lookup?page={page}&lookup=true
```

| Method | Endpoint | Description |
| :-------- | :------- | :-------------------------------- |
| `GET` | `/ems/employees/lookup?page={page}&lookup=true` | Get paginated list of employees and their id |

##
### 2)Department API's

#### Create department
```http
  POST /ems/departments
```

| Method | Endpoint | Description |
| :-------- | :------- | :-------------------------------- |
| `POST` | `/ems/departments` | Create a new department |

#### Update department
```http
  PATCH /ems/departments/{id}
```

| Method | Endpoint | Description |
| :-------- | :------- | :-------------------------------- |
| `PATCH` | `/ems/departments/{id}` | Update a department |

#### Delete department
```http
  DELETE /ems/departments/{id}
```

| Method | Endpoint | Description |
| :-------- | :------- | :-------------------------------- |
| `DELETE` | `/ems/departments/{id}` | Delete a department if no employee is assigned |

#### Get all departments
```http
  GET /ems/departments?page={page}
```

| Method | Endpoint | Description |
| :-------- | :------- | :-------------------------------- |
| `GET` | `/ems/departments?page={page}` | Get paginated list of Depatments |

#### Get departments with employee list
```http
  GET /ems/departments?page={page}&expand=employee
```

| Method | Endpoint | Description |
| :-------- | :------- | :-------------------------------- |
| `GET` | `/ems/departments?page={page}&expand=employee` | Get paginated list of Depatments with employee list |

##
## JSON schema
#### 1)Create Employee

```http
  POST /ems/employees
```
##### Request
{
  "name": "Aromal A P",
  "dateOfBirth": "2000-09-09",
  "salary": 55000,
  "department": { "id": 2 },
  "address": "Kannur, Kerala",
  "roleOrTitle": "Software Engineer",
  "joiningDate": "2024-03-15",
  "yearlyBonusPercentage": 10,
  "reportingManager": { "id": 1 }
}

##### Response
{
    "id": 402,
    "name": "Dheeraj A P",
    "dateOfBirth": "1999-09-09",
    "salary": 64000.0,
    "department": {
        "id": 2,
        "name": "Sales",
        "creationDate": "2025-10-25"
    },
    "address": "Thalassery, Kerala",
    "roleOrTitle": "Software Engineer",
    "joiningDate": "2024-02-15",
    "yearlyBonusPercentage": 10.0,
    "reportingManager": null
}
##
#### 2)Update Employee

```http
  PATCH /ems/employees/{id}
```

##### Request
{
  "salary": 85000,
  "address": "Thalassery, Kannur",
  "roleOrTitle": "Software Engineer",
  "yearlyBonusPercentage": 10,
  "department": { "id": 1 },
  "reportingManager": { "id": 257 }
}
##### Response
{
    "id": 402,
    "name": "Dheeraj A P",
    "dateOfBirth": "1999-09-09",
    "salary": 85000.0,
    "department": {
        "id": 1,
        "name": "Engineering",
        "creationDate": "2025-10-25"
    },
    "address": "Thalassery, Kannur",
    "roleOrTitle": "Software Engineer",
    "joiningDate": "2024-02-15",
    "yearlyBonusPercentage": 10.0,
    "reportingManager": {
        "id": 257,
        "name": "Ranjith",
        "dateOfBirth": "1995-03-22",
        "salary": 245000.0,
        "department": {
            "id": 3,
            "name": "Research and Development",
            "creationDate": "2025-10-25"
        },
        "address": "Kottayam, Kerala",
        "roleOrTitle": "Senior Manager",
        "joiningDate": "2012-06-11",
        "yearlyBonusPercentage": 10.0,
        "reportingManager": null
    }
}

##
#### 3)Update Employee department

```http
  PUT /ems/employees/{employeeId}/department/{departmentId}
```

##### Response
{
    "id": 402,
    "name": "Dheeraj A P",
    "dateOfBirth": "1999-09-09",
    "salary": 85000.0,
    "department": {
        "id": 3,
        "name": "Research and Development",
        "creationDate": "2025-10-25"
    },
    "address": "Thalassery, Kannur",
    "roleOrTitle": "Software Engineer",
    "joiningDate": "2024-02-15",
    "yearlyBonusPercentage": 10.0,
    "reportingManager": {
        "id": 257,
        "name": "Ranjith",
        "dateOfBirth": "1995-03-22",
        "salary": 245000.0,
        "department": {
            "id": 3,
            "name": "Research and Development",
            "creationDate": "2025-10-25"
        },
        "address": "Kottayam, Kerala",
        "roleOrTitle": "Senior Manager",
        "joiningDate": "2012-06-11",
        "yearlyBonusPercentage": 10.0,
        "reportingManager": null
    }
}

##
#### 4)Create department

```http
  POST /ems/departments
```

##### Request
{
  "name": "HR"
}
##### Response
{
    "id": 5,
    "name": "HR",
    "creationDate": "2025-10-27",
    "departmentHead": null,
    "employee": []
}

##
#### 5)Update department

```http
  PATCH /ems/departments{id}
```
##### Request
{
  "name": "Sales",
  "departmentHead": { "id": 267 }
}
##### Response
{
    "id": 5,
    "name": "HR",
    "creationDate": "2025-10-27",
    "departmentHead": {
         "id": 257,
        "name": "Ranjith",
        "dateOfBirth": "1995-03-22",
        "salary": 245000.0,
        "department": {
            "id": 3,
            "name": "Research and Development",
            "creationDate": "2025-10-25"
        },
        "address": "Kottayam, Kerala",
        "roleOrTitle": "Senior Manager",
        "joiningDate": "2012-06-11",
        "yearlyBonusPercentage": 10.0,
        "reportingManager": null
    },
    "employee": []
}


## Custom Exception

Custom Exceptions used:
######
1)InvalidREequestException
######
2)ResourceNotFoundException
######
3)MethodArgumentTypeMismatchEXception