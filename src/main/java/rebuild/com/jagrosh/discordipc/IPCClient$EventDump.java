package rebuild.com.jagrosh.discordipc;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/jagrosh/discordipc/IPCClient$Event.class
public final class IPCClient$EventDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/jagrosh/discordipc/IPCClient$Event", "Ljava/lang/Enum<Lcom/jagrosh/discordipc/IPCClient$Event;>;", "java/lang/Enum", null);

classWriter.visitSource("IPCClient.java", null);

classWriter.visitInnerClass("com/jagrosh/discordipc/IPCClient$Event", "com/jagrosh/discordipc/IPCClient", "Event", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "NULL", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "READY", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ERROR", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ACTIVITY_JOIN", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ACTIVITY_SPECTATE", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "ACTIVITY_JOIN_REQUEST", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "UNKNOWN", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "subscribable", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(793, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "$VALUES", "[Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/jagrosh/discordipc/IPCClient$Event;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(793, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/jagrosh/discordipc/IPCClient$Event;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/jagrosh/discordipc/IPCClient$Event");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;IZ)V", "(Z)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(809, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(810, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/jagrosh/discordipc/IPCClient$Event", "subscribable", "Z");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(811, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("subscribable", "Z", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "of", "(Ljava/lang/String;)Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(814, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(815, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "NULL", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(816, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/IPCClient$Event", "values", "()[Lcom/jagrosh/discordipc/IPCClient$Event;", false);
methodVisitor.visitVarInsn(ASTORE, 1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitInsn(ARRAYLENGTH);
methodVisitor.visitVarInsn(ISTORE, 2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitVarInsn(ISTORE, 3);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitFrame(Opcodes.F_APPEND,3, new Object[] {"[Lcom/jagrosh/discordipc/IPCClient$Event;", Opcodes.INTEGER, Opcodes.INTEGER}, 0, null);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitVarInsn(ILOAD, 2);
Label label4 = new Label();
methodVisitor.visitJumpInsn(IF_ICMPGE, label4);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(AALOAD);
methodVisitor.visitVarInsn(ASTORE, 4);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(817, label5);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "UNKNOWN", "Lcom/jagrosh/discordipc/IPCClient$Event;");
Label label6 = new Label();
methodVisitor.visitJumpInsn(IF_ACMPEQ, label6);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/jagrosh/discordipc/IPCClient$Event", "name", "()Ljava/lang/String;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/String", "equalsIgnoreCase", "(Ljava/lang/String;)Z", false);
methodVisitor.visitJumpInsn(IFEQ, label6);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(818, label7);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(816, label6);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitIincInsn(3, 1);
methodVisitor.visitJumpInsn(GOTO, label3);
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(820, label4);
methodVisitor.visitFrame(Opcodes.F_CHOP,3, null, 0, null);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "UNKNOWN", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(ARETURN);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLocalVariable("s", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, label5, label6, 4);
methodVisitor.visitLocalVariable("str", "Ljava/lang/String;", null, label0, label8, 0);
methodVisitor.visitMaxs(2, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isSubscribable", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(824, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/jagrosh/discordipc/IPCClient$Event", "subscribable", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/jagrosh/discordipc/IPCClient$Event;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/jagrosh/discordipc/IPCClient$Event;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(793, label0);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/jagrosh/discordipc/IPCClient$Event");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "NULL", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "READY", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ERROR", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ACTIVITY_JOIN", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ACTIVITY_SPECTATE", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ACTIVITY_JOIN_REQUEST", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitFieldInsn(GETSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "UNKNOWN", "Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(794, label0);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/IPCClient$Event");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("NULL");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/IPCClient$Event", "<init>", "(Ljava/lang/String;IZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "NULL", "Lcom/jagrosh/discordipc/IPCClient$Event;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(795, label1);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/IPCClient$Event");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("READY");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/IPCClient$Event", "<init>", "(Ljava/lang/String;IZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "READY", "Lcom/jagrosh/discordipc/IPCClient$Event;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(796, label2);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/IPCClient$Event");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ERROR");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/IPCClient$Event", "<init>", "(Ljava/lang/String;IZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ERROR", "Lcom/jagrosh/discordipc/IPCClient$Event;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(797, label3);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/IPCClient$Event");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ACTIVITY_JOIN");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/IPCClient$Event", "<init>", "(Ljava/lang/String;IZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ACTIVITY_JOIN", "Lcom/jagrosh/discordipc/IPCClient$Event;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(798, label4);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/IPCClient$Event");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ACTIVITY_SPECTATE");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/IPCClient$Event", "<init>", "(Ljava/lang/String;IZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ACTIVITY_SPECTATE", "Lcom/jagrosh/discordipc/IPCClient$Event;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(799, label5);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/IPCClient$Event");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("ACTIVITY_JOIN_REQUEST");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/IPCClient$Event", "<init>", "(Ljava/lang/String;IZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "ACTIVITY_JOIN_REQUEST", "Lcom/jagrosh/discordipc/IPCClient$Event;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(805, label6);
methodVisitor.visitTypeInsn(NEW, "com/jagrosh/discordipc/IPCClient$Event");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("UNKNOWN");
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/jagrosh/discordipc/IPCClient$Event", "<init>", "(Ljava/lang/String;IZ)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "UNKNOWN", "Lcom/jagrosh/discordipc/IPCClient$Event;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(793, label7);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/jagrosh/discordipc/IPCClient$Event", "$values", "()[Lcom/jagrosh/discordipc/IPCClient$Event;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/jagrosh/discordipc/IPCClient$Event", "$VALUES", "[Lcom/jagrosh/discordipc/IPCClient$Event;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
