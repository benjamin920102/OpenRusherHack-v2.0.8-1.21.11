package rebuild.com.github.weisj.jsvg.rh.attributes.font;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache.class
public final class FontResolver$FontCacheDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;

classWriter.visit(V1_8, ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "Ljava/lang/Enum<Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;>;", "java/lang/Enum", null);

classWriter.visitSource("FontResolver.java", null);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "com/github/weisj/jsvg/rh/attributes/font/FontResolver", "FontCache", ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_ENUM);

classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache$CacheKey", "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "CacheKey", ACC_PRIVATE | ACC_FINAL | ACC_STATIC);

{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "INSTANCE", "Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "cache", "Ljava/util/HashMap;", "Ljava/util/HashMap<Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache$CacheKey;Lcom/github/weisj/jsvg/rh/attributes/font/SVGFont;>;", null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(127, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;", null, null);
methodVisitor.visitParameter(null, 32768);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(127, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;I)V", "()V", null);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(128, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(131, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitTypeInsn(NEW, "java/util/HashMap");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/util/HashMap", "<init>", "()V", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "cache", "Ljava/util/HashMap;");
methodVisitor.visitInsn(RETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;", null, label0, label2, 0);
methodVisitor.visitMaxs(3, 3);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$000", "(Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;)Ljava/util/HashMap;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(128, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "cache", "Ljava/util/HashMap;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x0", "Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(127, label0);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "INSTANCE", "Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;");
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
methodVisitor.visitLineNumber(129, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("INSTANCE");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "<init>", "(Ljava/lang/String;I)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "INSTANCE", "Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(127, label1);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/font/FontResolver$FontCache;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();

return classWriter.toByteArray();
}
}
