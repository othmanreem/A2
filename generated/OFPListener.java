// Generated from /Users/reemothman/IdeaProjects/A2.3/OFP.g4 by ANTLR 4.13.1

  package generated;

import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link OFPParser}.
 */
public interface OFPListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link OFPParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(OFPParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(OFPParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#main}.
	 * @param ctx the parse tree
	 */
	void enterMain(OFPParser.MainContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#main}.
	 * @param ctx the parse tree
	 */
	void exitMain(OFPParser.MainContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#funcDecl}.
	 * @param ctx the parse tree
	 */
	void enterFuncDecl(OFPParser.FuncDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#funcDecl}.
	 * @param ctx the parse tree
	 */
	void exitFuncDecl(OFPParser.FuncDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#paramList}.
	 * @param ctx the parse tree
	 */
	void enterParamList(OFPParser.ParamListContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#paramList}.
	 * @param ctx the parse tree
	 */
	void exitParamList(OFPParser.ParamListContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#param}.
	 * @param ctx the parse tree
	 */
	void enterParam(OFPParser.ParamContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#param}.
	 * @param ctx the parse tree
	 */
	void exitParam(OFPParser.ParamContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(OFPParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(OFPParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(OFPParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(OFPParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by the {@code VariableDecl}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterVariableDecl(OFPParser.VariableDeclContext ctx);
	/**
	 * Exit a parse tree produced by the {@code VariableDecl}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitVariableDecl(OFPParser.VariableDeclContext ctx);
	/**
	 * Enter a parse tree produced by the {@code Assignment}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterAssignment(OFPParser.AssignmentContext ctx);
	/**
	 * Exit a parse tree produced by the {@code Assignment}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitAssignment(OFPParser.AssignmentContext ctx);
	/**
	 * Enter a parse tree produced by the {@code if}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterIf(OFPParser.IfContext ctx);
	/**
	 * Exit a parse tree produced by the {@code if}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitIf(OFPParser.IfContext ctx);
	/**
	 * Enter a parse tree produced by the {@code while}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterWhile(OFPParser.WhileContext ctx);
	/**
	 * Exit a parse tree produced by the {@code while}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitWhile(OFPParser.WhileContext ctx);
	/**
	 * Enter a parse tree produced by the {@code return}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterReturn(OFPParser.ReturnContext ctx);
	/**
	 * Exit a parse tree produced by the {@code return}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitReturn(OFPParser.ReturnContext ctx);
	/**
	 * Enter a parse tree produced by the {@code print}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterPrint(OFPParser.PrintContext ctx);
	/**
	 * Exit a parse tree produced by the {@code print}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitPrint(OFPParser.PrintContext ctx);
	/**
	 * Enter a parse tree produced by the {@code printLn}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterPrintLn(OFPParser.PrintLnContext ctx);
	/**
	 * Exit a parse tree produced by the {@code printLn}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitPrintLn(OFPParser.PrintLnContext ctx);
	/**
	 * Enter a parse tree produced by the {@code FunCall}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterFunCall(OFPParser.FunCallContext ctx);
	/**
	 * Exit a parse tree produced by the {@code FunCall}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitFunCall(OFPParser.FunCallContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(OFPParser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(OFPParser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#assign}.
	 * @param ctx the parse tree
	 */
	void enterAssign(OFPParser.AssignContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#assign}.
	 * @param ctx the parse tree
	 */
	void exitAssign(OFPParser.AssignContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void enterIfStmt(OFPParser.IfStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#ifStmt}.
	 * @param ctx the parse tree
	 */
	void exitIfStmt(OFPParser.IfStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#whileStmt}.
	 * @param ctx the parse tree
	 */
	void enterWhileStmt(OFPParser.WhileStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#whileStmt}.
	 * @param ctx the parse tree
	 */
	void exitWhileStmt(OFPParser.WhileStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void enterReturnStmt(OFPParser.ReturnStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#returnStmt}.
	 * @param ctx the parse tree
	 */
	void exitReturnStmt(OFPParser.ReturnStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void enterPrintStmt(OFPParser.PrintStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#printStmt}.
	 * @param ctx the parse tree
	 */
	void exitPrintStmt(OFPParser.PrintStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#printlnStmt}.
	 * @param ctx the parse tree
	 */
	void enterPrintlnStmt(OFPParser.PrintlnStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#printlnStmt}.
	 * @param ctx the parse tree
	 */
	void exitPrintlnStmt(OFPParser.PrintlnStmtContext ctx);
	/**
	 * Enter a parse tree produced by the {@code ArrayExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterArrayExpr(OFPParser.ArrayExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code ArrayExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitArrayExpr(OFPParser.ArrayExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code MulDivExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterMulDivExpr(OFPParser.MulDivExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code MulDivExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitMulDivExpr(OFPParser.MulDivExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code NewArrayExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterNewArrayExpr(OFPParser.NewArrayExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code NewArrayExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitNewArrayExpr(OFPParser.NewArrayExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code PrimaryExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterPrimaryExpr(OFPParser.PrimaryExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code PrimaryExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitPrimaryExpr(OFPParser.PrimaryExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code CompExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterCompExpr(OFPParser.CompExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code CompExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitCompExpr(OFPParser.CompExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterAddSubExpr(OFPParser.AddSubExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitAddSubExpr(OFPParser.AddSubExprContext ctx);
	/**
	 * Enter a parse tree produced by the {@code UnaryMinusExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void enterUnaryMinusExpr(OFPParser.UnaryMinusExprContext ctx);
	/**
	 * Exit a parse tree produced by the {@code UnaryMinusExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 */
	void exitUnaryMinusExpr(OFPParser.UnaryMinusExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#primary}.
	 * @param ctx the parse tree
	 */
	void enterPrimary(OFPParser.PrimaryContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#primary}.
	 * @param ctx the parse tree
	 */
	void exitPrimary(OFPParser.PrimaryContext ctx);
	/**
	 * Enter a parse tree produced by {@link OFPParser#argList}.
	 * @param ctx the parse tree
	 */
	void enterArgList(OFPParser.ArgListContext ctx);
	/**
	 * Exit a parse tree produced by {@link OFPParser#argList}.
	 * @param ctx the parse tree
	 */
	void exitArgList(OFPParser.ArgListContext ctx);
}