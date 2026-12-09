package rebuild.com.jagrosh.discordipc;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/jagrosh/discordipc/IPCClient$2.class
public final class IPCClient$2Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_SUPER | ACC_SYNTHETIC, "com/jagrosh/discordipc/IPCClient$2", null, "java/lang/Object", null);

classWriter.visitSource("IPCClient.java", null);

classWriter.visitOuterClass("com/jagrosh/discordipc/IPCClient", null, null);

classWriter.visitInnerClass("com/jagrosh/discordipc/IPCClient$Event", "com/jagrosh/discordipc/IPCClient", "Event", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/jagrosh/discordipc/IPCClient$2", null, null, ACC_STATIC | ACC_SYNTHETIC);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$SwitchMap$com$jagrosh$discordipc$IPCClient$Event", "[I", null, null);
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
Label label16 = new Label();
Label label17 = new Label();
methodVisitor.visitTryCatchBlock(label15, label16, label17, "java/lang/NoSuchFieldError");
Label label18 = new Label();
methodVisitor.visitLabel(label18);
methodVisitor.visitLineNumber(684, label18);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/IPCClient$Event", "values", "()[Lcom/jagrosh/discordipc/IPCClient$Event;", false);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitIntInsn(NEWARRAY, T_INT);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$2", "$SwitchMap$com$jagrosh$discordipc$IPCClient$Event", "[I");
methodVisitor.visitLabel(label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$2", "$SwitchMap$com$jagrosh$discordipc$IPCClient$Event", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "NULL", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/jagrosh/discordipc/IPCClient$Event", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label1);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$2", "$SwitchMap$com$jagrosh$discordipc$IPCClient$Event", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ERROR", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/jagrosh/discordipc/IPCClient$Event", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label4);
methodVisitor.visitJumpInsn(GOTO, label6);
methodVisitor.visitLabel(label5);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$2", "$SwitchMap$com$jagrosh$discordipc$IPCClient$Event", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ACTIVITY_JOIN", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/jagrosh/discordipc/IPCClient$Event", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label7);
methodVisitor.visitJumpInsn(GOTO, label9);
methodVisitor.visitLabel(label8);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label9);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$2", "$SwitchMap$com$jagrosh$discordipc$IPCClient$Event", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ACTIVITY_SPECTATE", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/jagrosh/discordipc/IPCClient$Event", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label10);
methodVisitor.visitJumpInsn(GOTO, label12);
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label12);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$2", "$SwitchMap$com$jagrosh$discordipc$IPCClient$Event", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ACTIVITY_JOIN_REQUEST", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/jagrosh/discordipc/IPCClient$Event", "ordinal", "()I", false);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label13);
methodVisitor.visitJumpInsn(GOTO, label15);
methodVisitor.visitLabel(label14);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label15);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$2", "$SwitchMap$com$jagrosh$discordipc$IPCClient$Event", "[I");
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "UNKNOWN", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/jagrosh/discordipc/IPCClient$Event", "ordinal", "()I", false);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitInsn(IASTORE);
methodVisitor.visitLabel(label16);
Label label19 = new Label();
methodVisitor.visitJumpInsn(GOTO, label19);
methodVisitor.visitLabel(label17);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"java/lang/NoSuchFieldError"});
methodVisitor.visitVarInsn(ASTORE, 0);
methodVisitor.visitLabel(label19);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(3, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
