package rebuild.org.newsclub.net.unix;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/newsclub/net/unix/SocketOptionsMapper.class
public final class SocketOptionsMapperDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER, "org/newsclub/net/unix/SocketOptionsMapper", null, "java/lang/Object", null);

classWriter.visitSource("SocketOptionsMapper.java", null);

classWriter.visitInnerClass("org/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef", "org/newsclub/net/unix/SocketOptionsMapper", "SocketOptionRef", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

classWriter.visitInnerClass("java/util/Map$Entry", "java/util/Map", "Entry", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "SOCKET_OPTIONS", "Ljava/util/Map;", "Ljava/util/Map<Ljava/net/SocketOption<*>;Lorg/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_STATIC, "SUPPORTED_SOCKET_OPTIONS", "Ljava/util/Set;", "Ljava/util/Set<Ljava/net/SocketOption<*>;>;", null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(34, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lorg/newsclub/net/unix/SocketOptionsMapper;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC, "registerSocketOption", "(Ljava/net/SocketOption;IZ)V", "<T:Ljava/lang/Object;>(Ljava/net/SocketOption<TT;>;IZ)V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(77, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "SOCKET_OPTIONS", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "org/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ILOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "org/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef", "<init>", "(IZ)V", false);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "put", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitInsn(POP);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(78, label1);
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("option", "Ljava/net/SocketOption;", "Ljava/net/SocketOption<TT;>;", label0, label2, 0);
methodVisitor.visitLocalVariable("socketOptionsId", "I", null, label0, label2, 1);
methodVisitor.visitLocalVariable("supported", "Z", null, label0, label2, 2);
methodVisitor.visitMaxs(6, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "resolve", "(Ljava/net/SocketOption;)Ljava/lang/Integer;", "(Ljava/net/SocketOption<*>;)Ljava/lang/Integer;", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(81, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "SOCKET_OPTIONS", "Ljava/util/Map;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "get", "(Ljava/lang/Object;)Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef");
methodVisitor.visitVarInsn(ASTORE, 1);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(82, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label2);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(83, label3);
methodVisitor.visitInsn(ACONST_NULL);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(85, label2);
methodVisitor.visitFrame(Opcodes.F_APPEND,1, new Object[] {"org/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef", "access$100", "(Lorg/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef;)I", false);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Integer", "valueOf", "(I)Ljava/lang/Integer;", false);
methodVisitor.visitInsn(ARETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("option", "Ljava/net/SocketOption;", "Ljava/net/SocketOption<*>;", label0, label4, 0);
methodVisitor.visitLocalVariable("ref", "Lorg/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef;", null, label1, label4, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(35, label0);
methodVisitor.visitTypeInsn(NEW, "java/util/HashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "SOCKET_OPTIONS", "Ljava/util/Map;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(57, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "java/net/StandardSocketOptions", "SO_KEEPALIVE", "Ljava/net/SocketOption;");
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "registerSocketOption", "(Ljava/net/SocketOption;IZ)V", false);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(58, label2);
methodVisitor.visitFieldInsn(GETSTATIC, "java/net/StandardSocketOptions", "SO_SNDBUF", "Ljava/net/SocketOption;");
methodVisitor.visitIntInsn(SIPUSH, 4097);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "registerSocketOption", "(Ljava/net/SocketOption;IZ)V", false);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(59, label3);
methodVisitor.visitFieldInsn(GETSTATIC, "java/net/StandardSocketOptions", "SO_RCVBUF", "Ljava/net/SocketOption;");
methodVisitor.visitIntInsn(SIPUSH, 4098);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "registerSocketOption", "(Ljava/net/SocketOption;IZ)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(60, label4);
methodVisitor.visitFieldInsn(GETSTATIC, "java/net/StandardSocketOptions", "SO_REUSEADDR", "Ljava/net/SocketOption;");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "registerSocketOption", "(Ljava/net/SocketOption;IZ)V", false);
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(61, label5);
methodVisitor.visitFieldInsn(GETSTATIC, "java/net/StandardSocketOptions", "SO_LINGER", "Ljava/net/SocketOption;");
methodVisitor.visitIntInsn(SIPUSH, 128);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "registerSocketOption", "(Ljava/net/SocketOption;IZ)V", false);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(62, label6);
methodVisitor.visitFieldInsn(GETSTATIC, "java/net/StandardSocketOptions", "IP_TOS", "Ljava/net/SocketOption;");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "registerSocketOption", "(Ljava/net/SocketOption;IZ)V", false);
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(63, label7);
methodVisitor.visitFieldInsn(GETSTATIC, "java/net/StandardSocketOptions", "TCP_NODELAY", "Ljava/net/SocketOption;");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "registerSocketOption", "(Ljava/net/SocketOption;IZ)V", false);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(65, label8);
methodVisitor.visitTypeInsn(NEW, "java/util/HashSet");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashSet", "<init>", "()V", false);
methodVisitor.visitVarInsn(ASTORE, 0);
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(67, label9);
methodVisitor.visitFieldInsn(GETSTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "SOCKET_OPTIONS", "Ljava/util/Map;");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map", "entrySet", "()Ljava/util/Set;", true);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "iterator", "()Ljava/util/Iterator;", true);
methodVisitor.visitVarInsn(ASTORE, 1);
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitFrame(Opcodes.F_APPEND,2, new Object[] {"java/util/Set", "java/util/Iterator"}, 0, null);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "hasNext", "()Z", true);
Label label11 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label11);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Iterator", "next", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/util/Map$Entry");
methodVisitor.visitVarInsn(ASTORE, 2);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(68, label12);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getValue", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "org/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef");
methodVisitor.visitMethodInsn(INVOKESTATIC, "org/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef", "access$000", "(Lorg/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef;)Z", false);
Label label13 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label13);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLineNumber(69, label14);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 2);
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Map$Entry", "getKey", "()Ljava/lang/Object;", true);
methodVisitor.visitTypeInsn(CHECKCAST, "java/net/SocketOption");
methodVisitor.visitMethodInsn(INVOKEINTERFACE, "java/util/Set", "add", "(Ljava/lang/Object;)Z", true);
methodVisitor.visitInsn(POP);
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(71, label13);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitJumpInsn(GOTO, label10);
methodVisitor.visitLabel(label11);
methodVisitor.visitLineNumber(72, label11);
methodVisitor.visitFrame(Opcodes.F_CHOP,1, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/util/Collections", "unmodifiableSet", "(Ljava/util/Set;)Ljava/util/Set;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "org/newsclub/net/unix/SocketOptionsMapper", "SUPPORTED_SOCKET_OPTIONS", "Ljava/util/Set;");
Label label15 = new Label();
methodVisitor.visitLabel(label15);
methodVisitor.visitLineNumber(73, label15);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitLocalVariable("en", "Ljava/util/Map$Entry;", "Ljava/util/Map$Entry<Ljava/net/SocketOption<*>;Lorg/newsclub/net/unix/SocketOptionsMapper$SocketOptionRef;>;", label12, label13, 2);
methodVisitor.visitLocalVariable("supportedOptions", "Ljava/util/Set;", "Ljava/util/Set<Ljava/net/SocketOption<*>;>;", label9, label15, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
