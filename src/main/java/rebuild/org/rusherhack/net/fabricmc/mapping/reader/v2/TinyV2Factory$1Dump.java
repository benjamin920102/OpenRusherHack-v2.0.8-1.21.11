package rebuild.org.rusherhack.net.fabricmc.mapping.reader.v2;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1.class
public final class TinyV2Factory$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER | ACC_SYNTHETIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", null, "java/lang/Object", null);

classWriter.visitSource("TinyV2Factory.java", null);

classWriter.visitOuterClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory", null, null);

classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

classWriter.visitInnerClass("org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory", "TinyState", ACC_PRIVATE | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$SwitchMap$net$fabricmc$mapping$reader$v2$TinyV2Factory$TinyState", "[I", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
Label label1 = new Label();
Label label2 = new Label();
methodVisitor.visitTryCatchBlock(label0, label1, label2, "java/lang/NoSuchFieldError");
Label label3 = new Label();
Label label4 = new Label();
Label label5 = new Label();
methodVisitor.visitTryCatchBlock(label3, label4, label5, "java/lang/NoSuchFieldError");
Label label6 = new Label();
Label label7 = new Label();
Label label8 = new Label();
methodVisitor.visitTryCatchBlock(label6, label7, label8, "java/lang/NoSuchFieldError");
Label label9 = new Label();
Label label10 = new Label();
Label label11 = new Label();
methodVisitor.visitTryCatchBlock(label9, label10, label11, "java/lang/NoSuchFieldError");
Label label12 = new Label();
Label label13 = new Label();
Label label14 = new Label();
methodVisitor.visitTryCatchBlock(label12, label13, label14, "java/lang/NoSuchFieldError");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(282, label15);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "values", "()[Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;", false);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitIntInsn(NEWARRAY, T_INT);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", "$SwitchMap$net$fabricmc$mapping$reader$v2$TinyV2Factory$TinyState", "[I");
methodVisitor.visitLabel(label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", "$SwitchMap$net$fabricmc$mapping$reader$v2$TinyV2Factory$TinyState", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "CLASS", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label1);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", "$SwitchMap$net$fabricmc$mapping$reader$v2$TinyV2Factory$TinyState", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "METHOD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label4);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", "$SwitchMap$net$fabricmc$mapping$reader$v2$TinyV2Factory$TinyState", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "FIELD", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label7);
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", "$SwitchMap$net$fabricmc$mapping$reader$v2$TinyV2Factory$TinyState", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "PARAMETER", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label10);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$1", "$SwitchMap$net$fabricmc$mapping$reader$v2$TinyV2Factory$TinyState", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "LOCAL_VARIABLE", "Lorg/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "org/rusherhack/net/fabricmc/mapping/reader/v2/TinyV2Factory$TinyState", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label13);
Label label16 = new Label();
methodVisitor.visitJumpInsn(GOTO, label16);
methodVisitor.visitLabel(label14);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label16);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
