package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/AFSocketCapability.class
public final class AFSocketCapabilityDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "org/newsclub/net/unix/AFSocketCapability", "Ljava/lang/Enum<Lorg/newsclub/net/unix/AFSocketCapability;>;", "java/lang/Enum", null);

classWriter.visitSource("AFSocketCapability.java", null);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_PEER_CREDENTIALS", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_ANCILLARY_MESSAGES", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_FILE_DESCRIPTORS", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_ABSTRACT_NAMESPACE", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_UNIX_DATAGRAMS", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_NATIVE_SOCKETPAIR", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_FD_AS_REDIRECT", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_TIPC", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_UNIX_DOMAIN", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_VSOCK", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_VSOCK_DGRAM", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_ZERO_LENGTH_SEND", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_UNSAFE", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_LARGE_PORTS", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "CAPABILITY_DARWIN", "Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "bitmask", "I", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "$VALUES", "[Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lorg/newsclub/net/unix/AFSocketCapability;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitLdcInsn(Type.getType("Lorg/newsclub/net/unix/AFSocketCapability;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/AFSocketCapability");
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
methodVisitor.visitLineNumber(153, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(154, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitVarInsn(ILOAD, 3);
methodVisitor.visitInsn(ISHL);
methodVisitor.visitFieldInsn(PUTFIELD, "org/newsclub/net/unix/AFSocketCapability", "bitmask", "I");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(155, label2);
methodVisitor.visitInsn(RETURN);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketCapability;", null, label0, label3, 0);
methodVisitor.visitLocalVariable("bit", "I", null, label0, label3, 3);
methodVisitor.visitMaxs(3, 4);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "getBitmask", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(158, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/newsclub/net/unix/AFSocketCapability", "bitmask", "I");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/AFSocketCapability;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lorg/newsclub/net/unix/AFSocketCapability;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitIntInsn(BIPUSH, 15);
methodVisitor.visitTypeInsn(ANEWARRAY, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_PEER_CREDENTIALS", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_ANCILLARY_MESSAGES", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_FILE_DESCRIPTORS", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_ABSTRACT_NAMESPACE", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_UNIX_DATAGRAMS", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_NATIVE_SOCKETPAIR", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_FD_AS_REDIRECT", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_TIPC", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_UNIX_DOMAIN", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_VSOCK", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_VSOCK_DGRAM", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 11);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_ZERO_LENGTH_SEND", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 12);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_UNSAFE", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 13);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_LARGE_PORTS", "Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_DARWIN", "Lorg/newsclub/net/unix/AFSocketCapability;");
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
methodVisitor.visitLineNumber(40, label0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_PEER_CREDENTIALS");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_PEER_CREDENTIALS", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(43, label1);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_ANCILLARY_MESSAGES");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_ANCILLARY_MESSAGES", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(46, label2);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_FILE_DESCRIPTORS");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_FILE_DESCRIPTORS", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(49, label3);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_ABSTRACT_NAMESPACE");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_ABSTRACT_NAMESPACE", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(52, label4);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_UNIX_DATAGRAMS");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_UNIX_DATAGRAMS", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(65, label5);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_NATIVE_SOCKETPAIR");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_NATIVE_SOCKETPAIR", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(72, label6);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_FD_AS_REDIRECT");
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_FD_AS_REDIRECT", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(80, label7);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_TIPC");
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_TIPC", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(93, label8);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_UNIX_DOMAIN");
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_UNIX_DOMAIN", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(103, label9);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_VSOCK");
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_VSOCK", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(112, label10);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_VSOCK_DGRAM");
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_VSOCK_DGRAM", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label11 = new Label();
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(124, label11);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_ZERO_LENGTH_SEND");
methodVisitor.visitIntInsn(BIPUSH, 11);
methodVisitor.visitIntInsn(BIPUSH, 11);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_ZERO_LENGTH_SEND", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(134, label12);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_UNSAFE");
methodVisitor.visitIntInsn(BIPUSH, 12);
methodVisitor.visitIntInsn(BIPUSH, 12);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_UNSAFE", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(142, label13);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_LARGE_PORTS");
methodVisitor.visitIntInsn(BIPUSH, 13);
methodVisitor.visitIntInsn(BIPUSH, 13);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_LARGE_PORTS", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(147, label14);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/AFSocketCapability");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("CAPABILITY_DARWIN");
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitIntInsn(BIPUSH, 14);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/AFSocketCapability", "<init>", "(Ljava/lang/String;II)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "CAPABILITY_DARWIN", "Lorg/newsclub/net/unix/AFSocketCapability;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(36, label15);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/AFSocketCapability", "$values", "()[Lorg/newsclub/net/unix/AFSocketCapability;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/AFSocketCapability", "$VALUES", "[Lorg/newsclub/net/unix/AFSocketCapability;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
