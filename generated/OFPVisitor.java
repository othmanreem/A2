// Generated from /Users/reemothman/IdeaProjects/A2.3/OFP.g4 by ANTLR 4.13.1

  package generated;

import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link OFPParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface OFPVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link OFPParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(OFPParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#main}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMain(OFPParser.MainContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#funcDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFuncDecl(OFPParser.FuncDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#paramList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParamList(OFPParser.ParamListContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#param}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParam(OFPParser.ParamContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(OFPParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(OFPParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by the {@code VariableDecl}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVariableDecl(OFPParser.VariableDeclContext ctx);
	/**
	 * Visit a parse tree produced by the {@code Assignment}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssignment(OFPParser.AssignmentContext ctx);
	/**
	 * Visit a parse tree produced by the {@code if}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIf(OFPParser.IfContext ctx);
	/**
	 * Visit a parse tree produced by the {@code while}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhile(OFPParser.WhileContext ctx);
	/**
	 * Visit a parse tree produced by the {@code return}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturn(OFPParser.ReturnContext ctx);
	/**
	 * Visit a parse tree produced by the {@code print}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrint(OFPParser.PrintContext ctx);
	/**
	 * Visit a parse tree produced by the {@code printLn}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintLn(OFPParser.PrintLnContext ctx);
	/**
	 * Visit a parse tree produced by the {@code FunCall}
	 * labeled alternative in {@link OFPParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFunCall(OFPParser.FunCallContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(OFPParser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#assign}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAssign(OFPParser.AssignContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#ifStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitIfStmt(OFPParser.IfStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#whileStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitWhileStmt(OFPParser.WhileStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#returnStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitReturnStmt(OFPParser.ReturnStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#printStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintStmt(OFPParser.PrintStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#printlnStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrintlnStmt(OFPParser.PrintlnStmtContext ctx);
	/**
	 * Visit a parse tree produced by the {@code ArrayExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArrayExpr(OFPParser.ArrayExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code MulDivExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitMulDivExpr(OFPParser.MulDivExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code NewArrayExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitNewArrayExpr(OFPParser.NewArrayExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code PrimaryExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimaryExpr(OFPParser.PrimaryExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code CompExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitCompExpr(OFPParser.CompExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code AddSubExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAddSubExpr(OFPParser.AddSubExprContext ctx);
	/**
	 * Visit a parse tree produced by the {@code UnaryMinusExpr}
	 * labeled alternative in {@link OFPParser#expr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitUnaryMinusExpr(OFPParser.UnaryMinusExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#primary}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitPrimary(OFPParser.PrimaryContext ctx);
	/**
	 * Visit a parse tree produced by {@link OFPParser#argList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitArgList(OFPParser.ArgListContext ctx);
}