package rebuild.org.rusherhack.local;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs org/rusherhack/local/LocalHttp$1.class
public final class LocalHttp$1Dump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(65, ACC_SUPER, "org/rusherhack/local/LocalHttp$1", null, "java/lang/Object", new String[] { "java/net/http/HttpResponse$ResponseInfo" });

classWriter.visitSource("LocalHttp.java", null);

classWriter.visitNestHost("org/rusherhack/local/LocalHttp");

classWriter.visitOuterClass("org/rusherhack/local/LocalHttp", "read", "(Ljava/net/http/HttpRequest;Ljava/net/http/HttpResponse$BodyHandler;)Ljava/net/http/HttpResponse;");

classWriter.visitInnerClass("org/rusherhack/local/LocalHttp$1", null, null, 0);

classWriter.visitInnerClass("java/net/http/HttpClient$Version", "java/net/http/HttpClient", "Version", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("java/net/http/HttpResponse$ResponseInfo", "java/net/http/HttpResponse", "ResponseInfo", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

classWriter.visitInnerClass("java/net/http/HttpResponse$BodyHandler", "java/net/http/HttpResponse", "BodyHandler", ACC_PUBLIC | ACC_STATIC | ACC_ABSTRACT | ACC_INTERFACE);

{
fieldVisitor = classWriter.visitField(ACC_FINAL | ACC_SYNTHETIC, "val$headers", "Ljava/net/http/HttpHeaders;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(0, "<init>", "(Ljava/net/http/HttpHeaders;)V", "()V", null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(36, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitFieldInsn(PUTFIELD, "org/rusherhack/local/LocalHttp$1", "val$headers", "Ljava/net/http/HttpHeaders;");
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Object", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "statusCode", "()I", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(37, label0);
methodVisitor.visitIntInsn(SIPUSH, 200);
methodVisitor.visitInsn(IRETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "headers", "()Ljava/net/http/HttpHeaders;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(38, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "org/rusherhack/local/LocalHttp$1", "val$headers", "Ljava/net/http/HttpHeaders;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "version", "()Ljava/net/http/HttpClient$Version;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(39, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "java/net/http/HttpClient$Version", "HTTP_1_1", "Ljava/net/http/HttpClient$Version;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
