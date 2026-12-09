package rebuild.org.rusherhack.net.fabricmc.mapping.reader.v2;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState.class
public final class TinyV2Factory$TinyStateDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
return classWriter.toByteArray();
}
private static final class Part0 implements Opcodes {
final ClassWriter classWriter;
Part0(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
classWriter.visit(V1_8, ACC_SUPER | ACC_ENUM | ACC_ABSTRACT, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "Ljava/lang/Enum<Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;>;", "java/lang/Enum", null);
classWriter.visitSource("TinyV2Factory.java", null);
classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory", "TinyState", ACC_PRIVATE | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);
classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$6", null, null, ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5", null, null, ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$4", null, null, ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$3", null, null, ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$2", null, null, ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$1", null, null, ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", null, null, ACC_STATIC | ACC_SYNTHETIC);
classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$PartGetter", "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory", "PartGetter", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CLASS", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "FIELD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "METHOD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "PARAMETER", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "LOCAL_VARIABLE", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "COMMENT", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL, "actualParts", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL, "namespaced", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(215, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "$VALUES", "[Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(215, label0);
methodVisitor.visitLdcInsn(Type.getType("Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;II)V", "(I)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(305, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "<init>", "(Ljava/lang/String;IIZ)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(306, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("actualParts", "I", null, label0, label2, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;IIZ)V", "(IZ)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(308, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(309, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "actualParts", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(310, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "namespaced", "Z");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(311, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("actualParts", "I", null, label0, label4, 3);
methodVisitor.visitLocalVariable("namespaced", "Z", null, label0, label4, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "get", "(ILjava/lang/String;)Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(314, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ASTORE, 2);
methodVisitor.visitInsn(ICONST_M1);
methodVisitor.visitVarInsn(ISTORE, 3);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "hashCode", "()I", false);
Label label1 = new Label();
Label label2 = new Label();
Label label3 = new Label();
Label label4 = new Label();
Label label5 = new Label();
Label label6 = new Label();
methodVisitor.visitLookupSwitchInsn(label6, new int[] { 99, 102, 109, 112, 118 }, new Label[] { label1, label2, label3, label4, label5 });
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"java/lang/String", Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn("c");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 3);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn("m");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ISTORE, 3);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn("f");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitVarInsn(ISTORE, 3);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn("p");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitVarInsn(ISTORE, 3);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitLdcInsn("v");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equals", "(Ljava/lang/Object;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label6);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitVarInsn(ISTORE, 3);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
Label label7 = new Label();
Label label8 = new Label();
Label label9 = new Label();
Label label10 = new Label();
Label label11 = new Label();
Label label12 = new Label();
methodVisitor.visitTableSwitchInsn(0, 4, label12, new Label[] { label7, label8, label9, label10, label11 });
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(316, label7);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ILOAD, 0);
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFNE, label13);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "CLASS", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
Label label14 = new Label();
methodVisitor.visitJumpInsn(GOTO, label14);
methodVisitor.visitLabel(label13);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "COMMENT", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitLabel(label14);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState"});
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(318, label8);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "METHOD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(320, label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "FIELD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(322, label10);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "PARAMETER", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(324, label11);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "LOCAL_VARIABLE", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(326, label12);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "java/lang/IllegalArgumentException");
methodVisitor.visitInsn(DUP);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitLdcInsn("Invalid identifier \"");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn("\"!");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/IllegalArgumentException", "<init>", "(Ljava/lang/String;)V", false);
methodVisitor.visitInsn(ATHROW);
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLocalVariable("indent", "I", null, label0, label15, 0);
methodVisitor.visitLocalVariable("identifier", "Ljava/lang/String;", null, label0, label15, 1);
methodVisitor.visitMaxs(4, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "checkPartCount", "(III)Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(331, label0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "namespaced", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "actualParts", "I");
methodVisitor.visitInsn(IADD);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "actualParts", "I");
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 4, new Object[] {"org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", Opcodes.INTEGER, Opcodes.INTEGER, Opcodes.INTEGER}, 2, new Object[] {Opcodes.INTEGER, Opcodes.INTEGER});
Label label3 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label3);
methodVisitor.visitInsn(ICONST_1);
Label label4 = new Label();
methodVisitor.visitJumpInsn(GOTO, label4);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label4);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("indent", "I", null, label0, label5, 1);
methodVisitor.visitLocalVariable("partCount", "I", null, label0, label5, 2);
methodVisitor.visitLocalVariable("namespaceCount", "I", null, label0, label5, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_ABSTRACT, "checkStack", "([Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;I)Z", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_ABSTRACT, "visit", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;[Ljava/lang/String;IZ)V", null, null);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "makeGetter", "([Ljava/lang/String;IZ)Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(339, label0);
methodVisitor.visitTypeInsn(NEW, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$PartGetter");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "actualParts", "I");
methodVisitor.visitInsn(IADD);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$PartGetter", "<init>", "(I[Ljava/lang/String;Z)V", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("parts", "[Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("indent", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("escapedStrings", "Z", null, label0, label1, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_SYNTHETIC, "<init>", "(Ljava/lang/String;IILorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(215, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x0", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("x1", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("x2", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("x3", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1;", null, label0, label1, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
}
}
private static final class Part1 implements Opcodes {
final ClassWriter classWriter;
Part1(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_SYNTHETIC, "<init>", "(Ljava/lang/String;IIZLorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1;)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(215, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "<init>", "(Ljava/lang/String;IIZ)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("x0", "Ljava/lang/String;", null, label0, label1, 1);
methodVisitor.visitLocalVariable("x1", "I", null, label0, label1, 2);
methodVisitor.visitLocalVariable("x2", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("x3", "Z", null, label0, label1, 4);
methodVisitor.visitLocalVariable("x4", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1;", null, label0, label1, 5);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(217, label0);
methodVisitor.visitTypeInsn(NEW, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$1");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CLASS");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$1", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "CLASS", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(229, label1);
methodVisitor.visitTypeInsn(NEW, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$2");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("FIELD");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$2", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "FIELD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(241, label2);
methodVisitor.visitTypeInsn(NEW, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$3");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("METHOD");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$3", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "METHOD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(253, label3);
methodVisitor.visitTypeInsn(NEW, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$4");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("PARAMETER");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$4", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "PARAMETER", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(265, label4);
methodVisitor.visitTypeInsn(NEW, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("LOCAL_VARIABLE");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "LOCAL_VARIABLE", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(277, label5);
methodVisitor.visitTypeInsn(NEW, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$6");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("COMMENT");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$6", "<init>", "(Ljava/lang/String;IIZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "COMMENT", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(215, label6);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitTypeInsn(ANEWARRAY, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "CLASS", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "FIELD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "METHOD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "PARAMETER", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "LOCAL_VARIABLE", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "COMMENT", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "$VALUES", "[Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(6, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
