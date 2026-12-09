package rebuild.com.github.weisj.jsvg.rh.nodes;
import jdk.internal.org.objectweb.asm.*;
// Reconstructs com/github/weisj/jsvg/rh/nodes/SVG.class
public final class SVGDump implements Opcodes {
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
classWriter.visit(V1_8, ACC_PUBLIC | ACC_FINAL | ACC_SUPER, "com/github/weisj/jsvg/rh/nodes/SVG", null, "com/github/weisj/jsvg/rh/nodes/container/CommonInnerViewContainer", null);
classWriter.visitSource("SVG.java", null);
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/ElementCategories;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("value");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Container");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Structural");
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = classWriter.visitAnnotation("Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/PermittedContent;", true);
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("categories");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Animation");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Descriptive");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Shape");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Structural");
annotationVisitor1.visitEnum(null, "Lcom/github/weisj/jsvg/rh/nodes/prototype/spec/Category;", "Gradient");
annotationVisitor1.visitEnd();
}
{
AnnotationVisitor annotationVisitor1 = annotationVisitor0.visitArray("anyOf");
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Anchor;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/ClipPath;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/filter/Filter;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Image;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Mask;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Marker;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Pattern;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/Style;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/text/Text;"));
annotationVisitor1.visit(null, Type.getType("Lcom/github/weisj/jsvg/rh/nodes/View;"));
annotationVisitor1.visitEnd();
}
annotationVisitor0.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PUBLIC | ACC_FINAL | ACC_STATIC, "TAG", "Ljava/lang/String;", null, "svg");
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "TOP_LEVEL_TRANSFORM_ORIGIN", "Lcom/github/weisj/jsvg/rh/attributes/Coordinate;", "Lcom/github/weisj/jsvg/rh/attributes/Coordinate<Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;>;", null);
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
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "FALLBACK_WIDTH", "F", null, new Float("300.0"));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE | ACC_FINAL | ACC_STATIC, "FALLBACK_HEIGHT", "F", null, new Float("150.0"));
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "isTopLevel", "Z", null, null);
fieldVisitor.visitEnd();
}
{
fieldVisitor = classWriter.visitField(ACC_PRIVATE, "animationPeriod", "Lcom/github/weisj/jsvg/rh/animation/AnimationPeriod;", null, null);
fieldVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "<init>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(57, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/CommonInnerViewContainer", "<init>", "()V", false);
methodVisitor.visitInsn(RETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/SVG;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "tagName", "()Ljava/lang/String;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(71, label0);
methodVisitor.visitLdcInsn("svg");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/SVG;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "isTopLevel", "()Z", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(75, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "isTopLevel", "Z");
methodVisitor.visitInsn(IRETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/SVG;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "animationPeriod", "()Lcom/github/weisj/jsvg/rh/animation/AnimationPeriod;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(79, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "animationPeriod", "Lcom/github/weisj/jsvg/rh/animation/AnimationPeriod;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/SVG;", null, label0, label1, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", null, null);
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(84, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "element", "()Lcom/github/weisj/jsvg/rh/parser/impl/ParsedElement;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/ParsedElement", "parent", "()Lcom/github/weisj/jsvg/rh/parser/impl/ParsedElement;", false);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNONNULL, label1);
methodVisitor.visitInsn(ICONST_1);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/github/weisj/jsvg/rh/nodes/SVG"});
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_FULL, 2, new Object[] {"com/github/weisj/jsvg/rh/nodes/SVG", "com/github/weisj/jsvg/rh/parser/impl/AttributeNode"}, 2, new Object[] {"com/github/weisj/jsvg/rh/nodes/SVG", Opcodes.INTEGER});
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "isTopLevel", "Z");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(85, label3);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/CommonInnerViewContainer", "build", "(Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;)V", false);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(86, label4);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/AttributeNode", "document", "()Lcom/github/weisj/jsvg/rh/parser/impl/ParsedDocument;", false);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/parser/impl/ParsedDocument", "animationPeriod", "()Lcom/github/weisj/jsvg/rh/animation/AnimationPeriod;", false);
methodVisitor.visitFieldInsn(PUTFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "animationPeriod", "Lcom/github/weisj/jsvg/rh/animation/AnimationPeriod;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(87, label5);
methodVisitor.visitInsn(RETURN);
Label label6 = new Label();
methodVisitor.visitLabel(label6);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/SVG;", null, label0, label6, 0);
methodVisitor.visitLocalVariable("attributeNode", "Lcom/github/weisj/jsvg/rh/parser/impl/AttributeNode;", null, label0, label6, 1);
methodVisitor.visitMaxs(2, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "outerLocation", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/Point2D;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(1, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(91, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "isTopLevel", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitTypeInsn(NEW, "java/awt/Point");
methodVisitor.visitInsn(DUP);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitInsn(ICONST_0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "java/awt/Point", "<init>", "(II)V", false);
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(92, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/CommonInnerViewContainer", "outerLocation", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)Ljava/awt/geom/Point2D;", false);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/SVG;", null, label0, label2, 0);
methodVisitor.visitLocalVariable("context", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label0, label2, 1);
methodVisitor.visitMaxs(4, 2);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "transformOrigin", "()Lcom/github/weisj/jsvg/rh/attributes/Coordinate;", "()Lcom/github/weisj/jsvg/rh/attributes/Coordinate<Lcom/github/weisj/jsvg/rh/attributes/value/LengthValue;>;", null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(97, label0);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "isTopLevel", "Z");
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFEQ, label1);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/nodes/SVG", "TOP_LEVEL_TRANSFORM_ORIGIN", "Lcom/github/weisj/jsvg/rh/attributes/Coordinate;");
methodVisitor.visitInsn(ARETURN);
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(98, label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/nodes/container/CommonInnerViewContainer", "transformOrigin", "()Lcom/github/weisj/jsvg/rh/attributes/Coordinate;", false);
methodVisitor.visitInsn(ARETURN);
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/SVG;", null, label0, label2, 0);
methodVisitor.visitMaxs(1, 1);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_PROTECTED, "defaultOverflow", "()Lcom/github/weisj/jsvg/rh/attributes/Overflow;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(103, label0);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/attributes/Overflow", "Hidden", "Lcom/github/weisj/jsvg/rh/attributes/Overflow;");
methodVisitor.visitInsn(ARETURN);
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/SVG;", null, label0, label1, 0);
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
methodVisitor = classWriter.visitMethod(ACC_PUBLIC, "sizeForTopLevel", "(Lcom/github/weisj/jsvg/rh/view/ViewBox;FF)Lcom/github/weisj/jsvg/rh/view/FloatSize;", null, null);
{
annotationVisitor0 = methodVisitor.visitAnnotation("Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(335544320, null, "Lorg/jetbrains/annotations/NotNull;", false);
annotationVisitor0.visitEnd();
}
{
annotationVisitor0 = methodVisitor.visitTypeAnnotation(369098752, null, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitAnnotableParameterCount(3, false);
{
annotationVisitor0 = methodVisitor.visitParameterAnnotation(0, "Lorg/jetbrains/annotations/Nullable;", false);
annotationVisitor0.visitEnd();
}
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(108, label0);
methodVisitor.visitVarInsn(ALOAD, 1);
Label label1 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label1);
methodVisitor.visitVarInsn(ALOAD, 1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/view/ViewBox", "size", "()Lcom/github/weisj/jsvg/rh/view/FloatSize;", false);
Label label2 = new Label();
methodVisitor.visitJumpInsn(GOTO, label2);
methodVisitor.visitLabel(label1);
methodVisitor.visitFrame(Opcodes.F_SAME, 0, null, 0, null);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/view/FloatSize");
methodVisitor.visitInsn(DUP);
methodVisitor.visitLdcInsn(new Float("100.0"));
methodVisitor.visitLdcInsn(new Float("100.0"));
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/view/FloatSize", "<init>", "(FF)V", false);
methodVisitor.visitLabel(label2);
methodVisitor.visitFrame(Opcodes.F_SAME1, 0, null, 1, new Object[] {"com/github/weisj/jsvg/rh/view/FloatSize"});
methodVisitor.visitVarInsn(ASTORE, 4);
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(109, label3);
methodVisitor.visitVarInsn(ALOAD, 4);
methodVisitor.visitVarInsn(FLOAD, 2);
methodVisitor.visitVarInsn(FLOAD, 3);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/renderer/animation/AnimationState", "NO_ANIMATION", "Lcom/github/weisj/jsvg/rh/renderer/animation/AnimationState;");
methodVisitor.visitMethodInsn(INVOKESTATIC, "com/github/weisj/jsvg/rh/renderer/MeasureContext", "createInitial", "(Lcom/github/weisj/jsvg/rh/view/FloatSize;FFLcom/github/weisj/jsvg/rh/renderer/animation/AnimationState;)Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", false);
methodVisitor.visitVarInsn(ASTORE, 5);
Label label4 = new Label();
methodVisitor.visitLabel(label4);
methodVisitor.visitLineNumber(110, label4);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/view/FloatSize");
methodVisitor.visitInsn(DUP);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "width", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label5 = new Label();
methodVisitor.visitLabel(label5);
methodVisitor.visitLineNumber(111, label5);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "viewBox", "Lcom/github/weisj/jsvg/rh/view/ViewBox;");
Label label6 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label6);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "viewBox", "Lcom/github/weisj/jsvg/rh/view/ViewBox;");
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/ViewBox", "width", "F");
Label label7 = new Label();
methodVisitor.visitJumpInsn(GOTO, label7);
methodVisitor.visitLabel(label6);
methodVisitor.visitFrame(Opcodes.F_FULL, 6, new Object[] {"com/github/weisj/jsvg/rh/nodes/SVG", "com/github/weisj/jsvg/rh/view/ViewBox", Opcodes.FLOAT, Opcodes.FLOAT, "com/github/weisj/jsvg/rh/view/FloatSize", "com/github/weisj/jsvg/rh/renderer/MeasureContext"}, 3, new Object[] {label4, label4, "com/github/weisj/jsvg/rh/geometry/size/Length"});
methodVisitor.visitLdcInsn(new Float("300.0"));
methodVisitor.visitLabel(label7);
methodVisitor.visitFrame(Opcodes.F_FULL, 6, new Object[] {"com/github/weisj/jsvg/rh/nodes/SVG", "com/github/weisj/jsvg/rh/view/ViewBox", Opcodes.FLOAT, Opcodes.FLOAT, "com/github/weisj/jsvg/rh/view/FloatSize", "com/github/weisj/jsvg/rh/renderer/MeasureContext"}, 4, new Object[] {label4, label4, "com/github/weisj/jsvg/rh/geometry/size/Length", Opcodes.FLOAT});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "orElseIfUnspecified", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label8 = new Label();
methodVisitor.visitLabel(label8);
methodVisitor.visitLineNumber(112, label8);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "height", "Lcom/github/weisj/jsvg/rh/geometry/size/Length;");
Label label9 = new Label();
methodVisitor.visitLabel(label9);
methodVisitor.visitLineNumber(113, label9);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "viewBox", "Lcom/github/weisj/jsvg/rh/view/ViewBox;");
Label label10 = new Label();
methodVisitor.visitJumpInsn(IFNULL, label10);
methodVisitor.visitVarInsn(ALOAD, 0);
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/nodes/SVG", "viewBox", "Lcom/github/weisj/jsvg/rh/view/ViewBox;");
methodVisitor.visitFieldInsn(GETFIELD, "com/github/weisj/jsvg/rh/view/ViewBox", "height", "F");
Label label11 = new Label();
methodVisitor.visitJumpInsn(GOTO, label11);
methodVisitor.visitLabel(label10);
methodVisitor.visitFrame(Opcodes.F_FULL, 6, new Object[] {"com/github/weisj/jsvg/rh/nodes/SVG", "com/github/weisj/jsvg/rh/view/ViewBox", Opcodes.FLOAT, Opcodes.FLOAT, "com/github/weisj/jsvg/rh/view/FloatSize", "com/github/weisj/jsvg/rh/renderer/MeasureContext"}, 4, new Object[] {label4, label4, Opcodes.FLOAT, "com/github/weisj/jsvg/rh/geometry/size/Length"});
methodVisitor.visitLdcInsn(new Float("150.0"));
methodVisitor.visitLabel(label11);
methodVisitor.visitFrame(Opcodes.F_FULL, 6, new Object[] {"com/github/weisj/jsvg/rh/nodes/SVG", "com/github/weisj/jsvg/rh/view/ViewBox", Opcodes.FLOAT, Opcodes.FLOAT, "com/github/weisj/jsvg/rh/view/FloatSize", "com/github/weisj/jsvg/rh/renderer/MeasureContext"}, 5, new Object[] {label4, label4, Opcodes.FLOAT, "com/github/weisj/jsvg/rh/geometry/size/Length", Opcodes.FLOAT});
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "orElseIfUnspecified", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitVarInsn(ALOAD, 5);
Label label12 = new Label();
methodVisitor.visitLabel(label12);
methodVisitor.visitLineNumber(114, label12);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Length", "resolve", "(Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;)F", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/view/FloatSize", "<init>", "(FF)V", false);
Label label13 = new Label();
methodVisitor.visitLabel(label13);
methodVisitor.visitLineNumber(110, label13);
methodVisitor.visitInsn(ARETURN);
Label label14 = new Label();
methodVisitor.visitLabel(label14);
methodVisitor.visitLocalVariable("this", "Lcom/github/weisj/jsvg/rh/nodes/SVG;", null, label0, label14, 0);
methodVisitor.visitLocalVariable("outerViewBox", "Lcom/github/weisj/jsvg/rh/view/ViewBox;", null, label0, label14, 1);
methodVisitor.visitLocalVariable("em", "F", null, label0, label14, 2);
methodVisitor.visitLocalVariable("ex", "F", null, label0, label14, 3);
methodVisitor.visitLocalVariable("size", "Lcom/github/weisj/jsvg/rh/view/FloatSize;", null, label3, label14, 4);
methodVisitor.visitLocalVariable("topLevelContext", "Lcom/github/weisj/jsvg/rh/renderer/MeasureContext;", null, label4, label14, 5);
methodVisitor.visitMaxs(5, 6);
methodVisitor.visitEnd();
}
{
methodVisitor = classWriter.visitMethod(ACC_STATIC, "<clinit>", "()V", null, null);
methodVisitor.visitCode();
Label label0 = new Label();
methodVisitor.visitLabel(label0);
methodVisitor.visitLineNumber(60, label0);
methodVisitor.visitTypeInsn(NEW, "com/github/weisj/jsvg/rh/attributes/Coordinate");
methodVisitor.visitInsn(DUP);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_WIDTH", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitLdcInsn(new Float("50.0"));
Label label1 = new Label();
methodVisitor.visitLabel(label1);
methodVisitor.visitLineNumber(61, label1);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitFieldInsn(GETSTATIC, "com/github/weisj/jsvg/rh/geometry/size/Unit", "PERCENTAGE_WIDTH", "Lcom/github/weisj/jsvg/rh/geometry/size/Unit;");
methodVisitor.visitLdcInsn(new Float("50.0"));
Label label2 = new Label();
methodVisitor.visitLabel(label2);
methodVisitor.visitLineNumber(62, label2);
methodVisitor.visitMethodInsn(INVOKEVIRTUAL, "com/github/weisj/jsvg/rh/geometry/size/Unit", "valueOf", "(F)Lcom/github/weisj/jsvg/rh/geometry/size/Length;", false);
methodVisitor.visitMethodInsn(INVOKESPECIAL, "com/github/weisj/jsvg/rh/attributes/Coordinate", "<init>", "(Ljava/lang/Object;Ljava/lang/Object;)V", false);
methodVisitor.visitFieldInsn(PUTSTATIC, "com/github/weisj/jsvg/rh/nodes/SVG", "TOP_LEVEL_TRANSFORM_ORIGIN", "Lcom/github/weisj/jsvg/rh/attributes/Coordinate;");
Label label3 = new Label();
methodVisitor.visitLabel(label3);
methodVisitor.visitLineNumber(60, label3);
methodVisitor.visitInsn(RETURN);
methodVisitor.visitMaxs(5, 0);
methodVisitor.visitEnd();
}
classWriter.visitEnd();
}
}
}
