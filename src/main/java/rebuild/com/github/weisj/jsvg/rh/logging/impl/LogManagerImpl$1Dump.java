package rebuild.com.github.weisj.jsvg.rh.logging.impl;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1.class
public final class LogManagerImpl$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER | ACC_SYNTHETIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1", null, "java/lang/Object", null);

classWriter.visitSource("LogManagerImpl.java", null);

classWriter.visitOuterClass("com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl", null, null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/logging/Logger$Level", "com/github/weisj/jsvg/rh/logging/Logger", "Level", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$SwitchMap$com$github$weisj$jsvg$logging$Logger$Level", "[I", null, null);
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
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(93, label12);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/logging/Logger$Level", "values", "()[Lcom/github/weisj/jsvg/rh/logging/Logger$Level;", false);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitIntInsn(NEWARRAY, T_INT);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1", "$SwitchMap$com$github$weisj$jsvg$logging$Logger$Level", "[I");
methodVisitor.visitLabel(label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1", "$SwitchMap$com$github$weisj$jsvg$logging$Logger$Level", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/Logger$Level", "DEBUG", "Lcom/github/weisj/jsvg/rh/logging/Logger$Level;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/logging/Logger$Level", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label1);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1", "$SwitchMap$com$github$weisj$jsvg$logging$Logger$Level", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/Logger$Level", "INFO", "Lcom/github/weisj/jsvg/rh/logging/Logger$Level;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/logging/Logger$Level", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label4);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1", "$SwitchMap$com$github$weisj$jsvg$logging$Logger$Level", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/Logger$Level", "WARNING", "Lcom/github/weisj/jsvg/rh/logging/Logger$Level;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/logging/Logger$Level", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label7);
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/impl/LogManagerImpl$1", "$SwitchMap$com$github$weisj$jsvg$logging$Logger$Level", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/logging/Logger$Level", "ERROR", "Lcom/github/weisj/jsvg/rh/logging/Logger$Level;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/logging/Logger$Level", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label10);
Label label13 = new Label();
methodVisitor.visitJumpInsn(GOTO, label13);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label13);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
