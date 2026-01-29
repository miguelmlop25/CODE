import cv2
import matplotlib.pyplot as plt

img = cv2.imread('C:/Users/migue/Downloads/imagennn.jpg')
img_yuv = cv2.cvtColor(img, cv2.COLOR_BGR2YUV)

img_yuv[:, :, 0] = cv2.equalizeHist(img_yuv[:, :, 0])
img_eq = cv2.cvtColor(img_yuv, cv2.COLOR_YUV2BGR)

cv2.imshow("Original", img)
cv2.imshow("Ecualizada", img_eq)
cv2.waitKey(0)
cv2.destroyAllWindows()

plt.figure(figsize=(12, 6))

plt.subplot(2, 2, 1)
plt.imshow(cv2.cvtColor(img, cv2.COLOR_BGR2RGB))
plt.title('Imagen Original')
plt.axis('off')

plt.subplot(2, 2, 2)
colors = ('b', 'g', 'r')
for i, color in enumerate(colors):
    hist = cv2.calcHist([img], [i], None, [256], [0, 256])
    plt.plot(hist, color=color)
    plt.xlim([0, 256])
plt.title('Histograma Original')

plt.subplot(2, 2, 3)
plt.imshow(cv2.cvtColor(img_eq, cv2.COLOR_BGR2RGB))
plt.title('Imagen Ecualizada')
plt.axis('off')

plt.subplot(2, 2, 4)
for i, color in enumerate(colors):
    hist = cv2.calcHist([img_eq], [i], None, [256], [0, 256])
    plt.plot(hist, color=color)
    plt.xlim([0, 256])
plt.title('Histograma Ecualizada')

plt.show()
