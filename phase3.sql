CREATE TABLE SERIES (
    Name VARCHAR(100),
    Publisher VARCHAR(100),
    Is_Ongoing BOOLEAN,
    End_ISBN INT,
    Series_ID INT,
    PRIMARY KEY (SERIES_ID)
);

CREATE TABLE BOOK (
    Author VARCHAR(100),
    Series_ID INT,
    Date_Published DATE NOT NULL,
    ISBN INT,
    Book_Type VARCHAR(50),
    Title VARCHAR(100),
    Previous_Book_ISBN INT,
    Arc_Name VARCHAR(100),
    PRIMARY KEY (ISBN),
    FOREIGN KEY (Arc_Name) REFERENCES ARC(Arc_Name),
    FOREIGN KEY (Previous_Book_ISBN) REFERENCES BOOK(ISBN),
    
);

CREATE TABLE READING_LIST (
    List_Name VARCHAR(100),
    Current VARCHAR(100),
    Reader_Name VARCHAR(100),
    FOREIGN KEY (Reader_name) REFERENCES READER(Name)
);

CREATE TABLE READER (
    Name VARCHAR(100),
    List_Name VARCHAR(100),
    PRIMARY KEY (Name),
    FOREIGN KEY (List_Name) REFERENCES READING_LIST(List_name)
);

CREATE TABLE ARC (
    Series_ID INT,
    Arc_Name VARCHAR(100),
    Is_Ongoing BOOLEAN,
    Most_Recent_Book_ISBN INT,
    Start_Book_ISBN INT,
    PRIMARY KEY (Series_ID, Arc_Name),
    FOREIGN KEY (SERIES_ID) REFERENCES SERIES(Series_ID)
);

CREATE TABLE GENRE (
    Main_Genre VARCHAR(100),
    Sub_Genre VARCHAR(100),
    Series_ID INT,
    PRIMARY KEY (Main_Genre, Sub_Genre, Series_ID)
);

CREATE TABLE READING_LIST_COMPLETED (
    Completed_Book_ISBN INT,
    Containing_List_Name VARCHAR(100),
    Containing_List_Reader_Name VARCHAR(100),
    FOREIGN KEY (Completed_Book_ISBN) REFERENCES READING_LIST(List_Name),
    FOREIGN KEY (Containing_List_Reader_Name) REFERENCES READING_LIST(Reader_Name)
);

CREATE TABLE READING_LIST_PLANNING (
    Planned_Book_ISBN INT,
    Containing_List_Name VARCHAR(100),
    Containing_List_Reader_Name VARCHAR(100),
    PRIMARY KEY (Planned_Book_ISBN, Containing_List_Names, Containing_List_Reader_Name)
);

CREATE TABLE BOOK_PART_OF_READING_LIST (
    ISBN INT,
    Completed_Book_ISBN INT,
    Containing_List_Name VARCHAR(100),
    Containing_List_Reader_Name VARCHAR(100),
    PRIMARY KEY (Completed_Book_ISBN, Containing_List_Name, Containing_List_Reader_Name),
    FOREIGN KEY (ISBN) REFERENCES BOOK(ISBN)
);