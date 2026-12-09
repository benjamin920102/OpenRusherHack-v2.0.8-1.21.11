package rebuild.org.rusherhack.net.fabricmc.mapping.reader.v2;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$6.class
public final class TinyV2Factory$TinyState$6Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER | ACC_ENUM, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$6", null, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", null);

classWriter.visitSource("TinyV2Factory.java", null);

classWriter.visitOuterClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", null, null);

classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory", "TinyState", ACC_PRIVATE | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$6", null, null, ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Ljava/lang/String;IIZ)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(277, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 4);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "<init>", "(Ljava/lang/String;IIZLorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1;)V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$6;", null, label0, label1, 0);
methodVisitor.visitLocalVariable("actualParts", "I", null, label0, label1, 3);
methodVisitor.visitLocalVariable("namespaced", "Z", null, label0, label1, 4);
methodVisitor.visitMaxs(6, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "checkStack", "([Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;I)Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(280, label0);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNE, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(281, label2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(282, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", "$SwitchMap$net$fabricmc$mapping$reader$v2$TinyV2Factory$TinyState", "[I");
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ISUB);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "ordinal", "()I", false);
methodVisitor.visitInsn(IALOAD);
Label label3 = new Label();
Label label4 = new Label();
methodVisitor.visitTableSwitchInsn(1, 5, label4, new Label[] { label3, label3, label3, label3, label3 });
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(289, label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(291, label4);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(IRETURN);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$6;", null, label0, label5, 0);
methodVisitor.visitLocalVariable("stack", "[Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", null, label0, label5, 1);
methodVisitor.visitLocalVariable("currentIndent", "I", null, label0, label5, 2);
methodVisitor.visitMaxs(4, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "visit", "(Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;[Ljava/lang/String;IZ)V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(297, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IADD);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory", "access$300", "(Ljava/lang/String;)Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor", "pushComment", "(Ljava/lang/String;)V", true);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(298, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState$6;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("visitor", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyVisitor;", null, label0, label2, 1);
methodVisitor.visitLocalVariable("parts", "[Ljava/lang/String;", null, label0, label2, 2);
methodVisitor.visitLocalVariable("indent", "I", null, label0, label2, 3);
methodVisitor.visitLocalVariable("escapedStrings", "Z", null, label0, label2, 4);
methodVisitor.visitMaxs(4, 5);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
