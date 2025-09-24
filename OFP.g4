grammar OFP;

@header {
  package generated;
}

/* ---------- Parser rules (structure) ---------- */

program : funcDecl* main funcDecl* ;

main : VOID MAIN_NAME '(' ')' block ;

funcDecl : type ID '(' paramList? ')' block ;

paramList : param (',' param)* ;
param : type ID ;

type
    : INT_TYPE ('[' ']')?
    | FLOAT_TYPE ('[' ']')?
    | BOOL_TYPE
    | CHAR_TYPE ('[' ']')?
    | STRING_TYPE
    ;

block : '{' stmt* '}' ;

stmt
    : varDecl  #VariableDecl
    | assign    #Assignment
    | ifStmt      #if
    | whileStmt  #while
    | returnStmt #return
    | printStmt #print
    | printlnStmt #printLn
    | ID '(' argList? ')' ';' #FunCall
    ;


    /** This is the way you recommended I design the statements. I just commented it because I’m not sure if it’s good design.
    stmt
    : type ID ('=' expr)? ';'   #VariableDecl
    | assign    #Assignment
    |  'if' '(' expr ')' (stmt|block) ('else' stmt|block)? ;   #if
    | 'while' '(' expr ')' (stmt|block);  #while
    | 'return' expr? '; #return
    | PRINT '(' expr ')' ';'  #print
    | PRINTLN '(' expr ')' ';'  #printLn
    | ID '(' argList? ')' ';' #FunCall
    ;
     */

varDecl : type ID ('=' expr)? ';';

assign
    : ID '=' expr ';'
    | ID '[' expr ']' '=' expr ';'
    ;


ifStmt
    : 'if' '(' expr ')' (stmt|block) ('else' (stmt|block))?
    ;

whileStmt : 'while' '(' expr ')' (stmt|block);

returnStmt : 'return' expr? ';' ;

printStmt  : PRINT '(' expr ')' ';' ;
printlnStmt: PRINTLN '(' expr ')' ';' ;

/* Expression grammar with precedence (higher precedence first) */

expr
    :'-'expr             # UnaryMinusExpr
    | expr op=('*'|'/') expr   # MulDivExpr
    | expr op=('+'|'-') expr   # AddSubExpr
    | expr op=('<'|'>'|'==') expr # CompExpr
    | '{' expr (',' expr )* '}'          #ArrayExpr
    | NEW type '[' expr ']'             # NewArrayExpr
    | primary                          # PrimaryExpr
    ;


primary
    : '(' expr ')'
    | NEW type '[' expr ']'
    | ID '(' argList? ')'
    | ID '[' expr ']'
    | ID '.' LENGTH
    | ID
    | INT
    | FLOAT
    | CHAR
    | STRING
    | BOOL
    ;

argList : expr (',' expr)*;

/* ---------- Lexer rules (tokens) ---------- */

/* keywords (placed before ID so they are recognized as keywords) */
ELSE     : 'else' ;
LENGTH   : 'length';
NEW      : 'new'   ;
VOID     : 'void' ;
PRINT    : 'print' ;
PRINTLN  : 'println' ;

/* types as keyword tokens (avoid confusion with INT literal) */
INT_TYPE   : 'int' ;
FLOAT_TYPE : 'float' ;
BOOL_TYPE  : 'bool' ;
CHAR_TYPE  : 'char' ;
STRING_TYPE: 'string' ;
MAIN_NAME  : 'main' ;

/* boolean literals */
BOOL  : 'true' | 'false' ;

/* literals */
INT   :'0' | [1-9][0-9]* ;
FLOAT
    : '0' '.' [0-9]+
    | [1-9][0-9]* '.' [0-9]+
    ;

CHAR  : '\'' [a-zA-Z] '\'' ;
STRING : '"' [a-zA-Z!.,?=:() ]* '"' ;

/* identifiers (only letters) */
ID : [a-zA-Z]+ ;

/* skip whitespace and single-line comments starting with # */
WS      : [ \t\r\n]+ -> skip ;
COMMENT : '#' ~[\r\n]* -> skip ;
