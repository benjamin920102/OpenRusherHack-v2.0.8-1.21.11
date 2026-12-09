package rebuild.com.github.weisj.jsvg.rh.attributes;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align.class
public final class PreserveAspectRatio$AlignDump implements Opcodes {
public static byte[] dump() throws Exception {
ClassWriter classWriter = new ClassWriter(0);
new Part0(classWriter).emit();
new Part1(classWriter).emit();
return classWriter.toByteArray();
}
private static final class Part0 implements Opcodes {
final ClassWriter classWriter;
Part0(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER | ACC_ENUM, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "Ljava/lang/Enum<Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;>;", "java/lang/Enum", null);
classWriter.visitSource("PreserveAspectRatio.java", null);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio", "Align", ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM);
classWriter.visitInnerClass("com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio", "AlignType", ACC_PRIVATE | ACC_STATIC | ACC_ENUM | ACC_ABSTRACT);
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "None", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "xMinYMin", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "xMidYMin", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "xMaxYMin", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "xMinYMid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "xMidYMid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "xMaxYMid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "xMinYMax", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "xMidYMax", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC | ACC_ENUM, "xMaxYMax", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "xAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL, "yAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;", null, null);
{
annotationVisitor0 = fieldVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = fieldVisitor.visitTypeAnnotation(318767104, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC | ACC_SYNTHETIC, "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "values", "()[Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "[Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", "clone", "()Ljava/lang/Object;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "[Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(1, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC | ACC_STATIC, "valueOf", "(Ljava/lang/String;)Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
methodVisitor.visitParameter(null, 32768);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitLdcInsn(Type.getType("Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;"));
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESTATIC, "java/lang/Enum", "valueOf", "(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;", false);
methodVisitor.visitTypeInsn(CHECKCAST, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("name", "Ljava/lang/String;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE, "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", "(Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", null);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 4096);
methodVisitor.visitParameter(null, 0);
methodVisitor.visitParameter(null, 0);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369164288, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(2, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(1, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(129, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitVarInsn(ILOAD, 2);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/Enum", "<init>", "(Ljava/lang/String;I)V", false);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(130, label1);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 3);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(131, label2);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "yAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(132, label3);
methodVisitor.visitInsn(RETURN);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, label0, label4, 0);
methodVisitor.visitLocalVariable("xAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;", null, label0, label4, 3);
methodVisitor.visitLocalVariable("yAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;", null, label0, label4, 4);
methodVisitor.visitMaxs(3, 5);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "toString", "()Ljava/lang/String;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(136, label0);
methodVisitor.visitTypeInsn(NEW, "java/lang/StringBuilder");
methodVisitor.visitInsn(DUP);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/lang/StringBuilder", "<init>", "()V", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "name", "()Ljava/lang/String;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn("{");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn(", ");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "yAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/Object;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitLdcInsn("}");
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "append", "(Ljava/lang/String;)Ljava/lang/StringBuilder;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "java/lang/StringBuilder", "toString", "()Ljava/lang/String;", false);
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, label0, label1, 0);
methodVisitor.visitMaxs(2, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PRIVATE | ACC_STATIC | ACC_SYNTHETIC, "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitIntInsn(BIPUSH, 10);
methodVisitor.visitTypeInsn(ANEWARRAY, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "None", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMinYMin", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMidYMin", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMaxYMin", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMinYMid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMidYMid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMaxYMid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMinYMax", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMidYMax", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(DUP);
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMaxYMax", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(AASTORE);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitMaxs(4, 0);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$100", "(Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;)Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x0", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC | ACC_SYNTHETIC, "access$200", "(Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;)Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(61, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "yAlign", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("x0", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
}
}
private static final class Part1 implements Opcodes {
final ClassWriter classWriter;
Part1(ClassWriter classWriter){this.classWriter=classWriter;}
void emit() throws Exception {
FieldVisitor fieldVisitor;
RecordComponentVisitor recordComponentVisitor;
MethodVisitor methodVisitor;
AnnotationVisitor annotationVisitor0;
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(69, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("None");
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Min", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Min", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "None", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(75, label1);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("xMinYMin");
methodVisitor.visitInsn(ICONST_1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Min", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Min", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMinYMin", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(81, label2);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("xMidYMin");
methodVisitor.visitInsn(ICONST_2);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Mid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Min", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMidYMin", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(87, label3);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("xMaxYMin");
methodVisitor.visitInsn(ICONST_3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Max", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Min", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMaxYMin", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(93, label4);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("xMinYMid");
methodVisitor.visitInsn(ICONST_4);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Min", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Mid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMinYMid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(99, label5);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("xMidYMid");
methodVisitor.visitInsn(ICONST_5);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Mid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Mid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMidYMid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLineNumber(106, label6);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("xMaxYMid");
methodVisitor.visitIntInsn(BIPUSH, 6);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Max", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Mid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMaxYMid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label7 = new Label();
methodVisitor.visitLabel(label7);
methodVisitor.visitLineNumber(112, label7);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("xMinYMax");
methodVisitor.visitIntInsn(BIPUSH, 7);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Min", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Max", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMinYMax", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(118, label8);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("xMidYMax");
methodVisitor.visitIntInsn(BIPUSH, 8);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Mid", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Max", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMidYMax", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(124, label9);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn("xMaxYMax");
methodVisitor.visitIntInsn(BIPUSH, 9);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Max", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType", "Max", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;");
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "<init>", "(Ljava/lang/String;ILcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$AlignType;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "xMaxYMax", "Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
Label label10 = new Label();
methodVisitor.visitLabel(label10);
methodVisitor.visitLineNumber(61, label10);
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "$values", "()[Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align", "$VALUES", "[Lcom/github/weisj/jsvg/rh/attributes/PreserveAspectRatio$Align;");
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(6, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
