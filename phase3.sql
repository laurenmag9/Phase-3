CREATE TABLE SERIES (
    Name VARCHAR(100),
    Publisher VARCHAR(100),
    Is_Ongoing BOOLEAN,
    End_ISBN VARCHAR(13),
    Series_ID INT,
    PRIMARY KEY (SERIES_ID)
);

CREATE TABLE ARC (
    Series_ID INT,
    Arc_Name VARCHAR(100),
    Is_Ongoing BOOLEAN,
    Most_Recent_Book_ISBN VARCHAR(13),
    Start_Book_ISBN VARCHAR(13),
    PRIMARY KEY (Series_ID, Arc_Name),
    FOREIGN KEY (SERIES_ID) REFERENCES SERIES(Series_ID)
);

CREATE TABLE GENRE (
    Main_Genre VARCHAR(100),
    Sub_Genre VARCHAR(100),
    Series_ID INT,
    PRIMARY KEY (Main_Genre, Sub_Genre, Series_ID)
);

CREATE TABLE BOOK (
    Author              VARCHAR(100),
    Series_ID           INT NOT NULL,
    Date_Published      DATE NOT NULL,
    ISBN                VARCHAR(13),
    Book_Type           VARCHAR(50),
    Title               VARCHAR(100),
    Previous_Book_ISBN  VARCHAR(13),
    Arc_Name            VARCHAR(100),
    PRIMARY KEY (ISBN),
    FOREIGN KEY (Series_ID, Arc_Name) REFERENCES ARC(Series_ID, Arc_Name),
    FOREIGN KEY (Previous_Book_ISBN) REFERENCES BOOK(ISBN)
);

CREATE TABLE READER (
    Name VARCHAR(100),
    PRIMARY KEY (Name)
);

CREATE TABLE READING_LIST (
    Reader_Name VARCHAR(100),
    List_Name   VARCHAR(100),
    Current     VARCHAR(13),
    PRIMARY KEY (Reader_Name, List_Name),
    FOREIGN KEY (Reader_Name) REFERENCES READER(Name),
    FOREIGN KEY (Current) REFERENCES BOOK(ISBN)
);

CREATE TABLE READING_LIST_COMPLETED (
    Completed_Book_ISBN         VARCHAR(13),
    Containing_List_Name        VARCHAR(100),
    Containing_List_Reader_Name VARCHAR(100),
    PRIMARY KEY (Completed_Book_ISBN, Containing_List_Reader_Name, Containing_List_Name),
    FOREIGN KEY (Completed_Book_ISBN) REFERENCES BOOK(ISBN),
    FOREIGN KEY (Containing_List_Reader_Name, Containing_List_Name)
        REFERENCES READING_LIST(Reader_Name, List_Name)
);

CREATE TABLE READING_LIST_PLANNING (
    Planned_Book_ISBN VARCHAR(13),
    Containing_List_Name VARCHAR(100),
    Containing_List_Reader_Name VARCHAR(100),
    PRIMARY KEY (Planned_Book_ISBN, Containing_List_Name, Containing_List_Reader_Name)
);

CREATE TABLE BOOK_PART_OF_READING_LIST (
    ISBN VARCHAR(13),
    Completed_Book_ISBN VARCHAR(13),
    Containing_List_Name VARCHAR(100),
    Containing_List_Reader_Name VARCHAR(100),
    PRIMARY KEY (Completed_Book_ISBN, Containing_List_Name, Containing_List_Reader_Name),
    FOREIGN KEY (ISBN) REFERENCES BOOK(ISBN)
);
