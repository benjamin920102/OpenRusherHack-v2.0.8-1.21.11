package rebuild.org.rusherhack.net.fabricmc.mapping.reader.v2;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5.class
public final class TinyV2Factory$TinyState$5Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER | ACC_ENUM, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5", null, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", null);

classWriter.visitSource("TinyV2Factory.java", null);

classWriter.visitOuterClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", null, null);

classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory", "TinyState", ACC_PRIVATE | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5", null, null, ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Ljava/lang/String;II)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(265, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "<init>", "(Ljava/lang/String;IILorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("actualParts", "I", null, label0, label1, 3);
methodVisitor.visitMaxs(5, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "checkStack", "([Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;I)Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(268, label0);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(ICONST_2);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPNE, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5", "METHOD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitJumpInsn(IF_ACMPNE, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {Opcodes.INTEGER});
methodVisitor.visitInsn(IRETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("stack", "[Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, label0, label3, 1);
methodVisitor.visitLocalVariable("currentIndent", "I", null, label0, label3, 2);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "visit", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;[Ljava/lang/String;IZ)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(273, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5", "makeGetter", "([Ljava/lang/String;IZ)Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I", false);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "parseInt", "(Ljava/lang/String;)I", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor", "pushLocalVariable", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/MappingGetter;III)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(274, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$5;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("visitor", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("parts", "[Ljava/lang/String;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("indent", "I", null, label0, label2, 3);
methodVisitor.visitLocalVariable("escapedStrings", "Z", null, label0, label2, 4);
methodVisitor.visitMaxs(7, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
